package com.binus.legacystore.managers;

import com.binus.legacystore.*;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.OrderItem;
import com.binus.legacystore.entities.Product;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

public class OrderManager {

    public List<Order> orders = new ArrayList<>();

    private int nextOrderId = 1001;

    private EmailService emailService = new EmailService();
    private Logger logger = new Logger("[ORDER]");
    private static volatile OrderManager instance;
    private final CustomerManager customerManager = CustomerManager.getInstance();
    private final InventoryManager inventory = InventoryManager.getInstance();

    public static OrderManager getInstance() {
        OrderManager result = instance;
        if (result != null) {
            return result;
        }
        synchronized (OrderManager.class){
            if (instance == null){
                instance = new OrderManager();
            }
            return instance;
        }
    }

    public Order createOrder(int customerId,
                             Map<Integer, Integer> productQuantities,
                             String paymentType,
                             String shippingMethod,
                             String couponCode,
                             boolean isGift,
                             String giftMessage) {

        Customer customer = customerManager.findCustomer(customerId);
        if (customer == null) {
            logger.log("ERROR: Customer not found: " + customerId);
            return null;
        }
        if (!customer.isActive()) {
            logger.log("ERROR: Customer is inactive");
            return null;
        }

        Order order = new Order();
        order.orderId = nextOrderId++;
        order.customerId = customerId;

        double subtotal = 0;
        double totalWeight = 0;

        for (Map.Entry<Integer, Integer> entry : productQuantities.entrySet()) {
            int productId = entry.getKey();
            int quantity = entry.getValue();

            Product product = null;
            for (Product p : inventory.getAllProducts()) {
                if (p.getProductId() == productId) {
                    product = p;
                    break;
                }
            }
            if (product == null) {
                logger.log("Product not found: " + productId);
                continue;
            }
            if (!product.isAvailable()) {
                logger.log("Product not available: " + product.getName());
                continue;
            }
            if (product.getStockQuantity() < quantity) {
                logger.log("Insufficient stock for: " + product.getName());
                continue;
            }

            OrderItem item = new OrderItem();
            item.productId = productId;
            item.productName = product.getName();
            item.quantity = quantity;
            item.unitPrice = product.getPrice();
            item.subtotal = product.getPrice() * quantity;
            order.items.add(item);

            subtotal += item.subtotal;
            totalWeight += product.getWeight() * quantity;

            product.setStockQuantity(product.getStockQuantity() - quantity);
        }

        if (order.items.isEmpty()) {
            logger.log("ERROR: No valid items in order");
            return null;
        }
        // This can be it own class
        double discount = customer.getDiscount(subtotal);
        // This can be it own class
        if (couponCode != null && !couponCode.isEmpty()) {
            if (couponCode.equals("DISKON10")) {
                discount += subtotal * 0.10;
            } else if (couponCode.equals("DISKON20")) {
                discount += subtotal * 0.20;
            } else if (couponCode.equals("FREESHIP")) {
                // free shipping handled below
            } else if (couponCode.equals("NEWUSER")) {
                if (customer.getYearJoined() == Calendar.getInstance().get(Calendar.YEAR)) {
                    discount += subtotal * 0.15;
                }
            }
        }
        // This can be it own class
        double shipping = 0;
        if (shippingMethod.equals("REGULAR")) {
            shipping = totalWeight * 5000;
            if (shipping < 15000) shipping = 15000;
        } else if (shippingMethod.equals("EXPRESS")) {
            shipping = totalWeight * 10000;
            if (shipping < 25000) shipping = 25000;
        } else if (shippingMethod.equals("OVERNIGHT")) {
            shipping = totalWeight * 20000;
            if (shipping < 50000) shipping = 50000;
        } else if (shippingMethod.equals("PICKUP")) {
            shipping = 0;
        }
        if (couponCode != null && couponCode.equals("FREESHIP")) {
            shipping = 0;
        }

        double tax = (subtotal - discount) * 0.11;
        double total = subtotal - discount + shipping + tax;
        // This can be it own class
        boolean paymentSuccess = false;
        if (paymentType.equals("CASH")) {
            paymentSuccess = true;
        } else if (paymentType.equals("CREDIT_CARD")) {
            paymentSuccess = total <= 100000000;
        } else if (paymentType.equals("BANK_TRANSFER")) {
            paymentSuccess = true;
        } else if (paymentType.equals("E_WALLET")) {
            paymentSuccess = total <= 20000000;
        } else {
            logger.log("Unknown payment type: " + paymentType);
            return null;
        }

        if (!paymentSuccess) {
            for (OrderItem item : order.items) {
                for (Product p : inventory.getAllProducts()) {
                    if (p.getProductId() == item.productId) {
                        p.setStockQuantity(p.getStockQuantity() + item.quantity);
                        break;
                    }
                }
            }
            logger.log("Payment failed for order");
            return null;
        }

        order.subtotal = subtotal;
        order.discount = discount;
        order.shipping = shipping;
        order.tax = tax;
        order.total = total;
        order.paymentType = paymentType;
        order.shippingMethod = shippingMethod;
        order.couponCode = couponCode;
        order.status = "PAID";
        order.isGift = isGift;
        order.giftMessage = giftMessage;

        customer.setTotalSpent(customer.getTotalSpent() + total);
        customer.addHistory(order.orderId);

        orders.add(order);

        emailService.sendOrderConfirmation(customer, order);

        logger.log("Order created: " + order.orderId + " for " + customer.getName());
        return order;
    }
    public Order findOrder(int orderId) {
        for (Order o : orders) {
            if (o.orderId == orderId) return o;
        }
        return null;
    }

    public boolean cancelOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            logger.log("Order not found: " + orderId);
            return false;
        }
        if (order.status.equals("SHIPPED") || order.status.equals("DELIVERED")) {
            logger.log("Cannot cancel order in status: " + order.status);
            return false;
        }

        for (OrderItem item : order.items) {
            Product p =  inventory.findById(item.productId);
            if (p != null) {
                p.setStockQuantity(p.getStockQuantity() + item.quantity);
            }
        }

        Customer c = customerManager.findCustomer(order.customerId);
        if (c != null) {
            c.setTotalSpent(c.getTotalSpent() - order.total);
        }

        order.status = "CANCELLED";
        logger.log("Order cancelled: " + orderId);
        return true;
    }

    public boolean shipOrder(int orderId, String trackingNumber) {
        Order order = findOrder(orderId);
        if (order == null) return false;
        if (!order.status.equals("PAID")) {
            logger.log("Order not in PAID status: " + orderId);
            return false;
        }
        order.status = "SHIPPED";
        order.trackingNumber = trackingNumber;
        order.shippedDate = new java.util.Date();
        Customer c = customerManager.findCustomer(order.customerId);
        if (c != null) {
            emailService.sendShipmentNotification(c, order);
        }
        return true;
    }

    public ArrayList<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public double getCustomerTotalSpent(int customerId) {
        Customer c = customerManager.findCustomer(customerId);
        if (c == null) return 0;
        double total = 0;
        for (Order o : getAllOrders()) {
            if (o.customerId == customerId && !o.status.equals("CANCELLED")) {
                total += o.total;
            }
        }
        return total;
    }

}
