package com.binus.legacystore.managers;

import com.binus.legacystore.*;
import com.binus.legacystore.entities.*;

import java.util.ArrayList;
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

    public Order createOrder(Cart cart) {
        Customer customer = cart.getCustomer();
        if (customer == null) {
            logger.log("ERROR: Customer not found: " + customer.getId());
            return null;
        }
        if (!customer.isActive()) {
            logger.log("ERROR: Customer is inactive");
            return null;
        }

        Order order = new Order();
        order.setOrderId(nextOrderId++);
        order.setCustomerId(customer.getId());

        double subtotal = 0;
        double totalWeight = 0;

        for (Map.Entry<Product, Integer> entry : cart.getItems().entrySet()) {
            int productId = entry.getKey().getProductId();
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
            order.getItems().add(item);

            subtotal += item.subtotal;
            totalWeight += product.getWeight() * quantity;

            product.setStockQuantity(product.getStockQuantity() - quantity);
        }

        if (order.getItems().isEmpty()) {
            logger.log("ERROR: No valid items in order");
            return null;
        }

        ICoupon coupon = cart.getCoupon();
        Shipping cship = cart.getShipping();
        if (cship == null){
            logger.log("ERROR: Please add shipping method");
            return null;
        }
        double discount = customer.getDiscount(subtotal) + (coupon != null ? coupon.applyCoupon(subtotal, customer) : 0 );

        double shipping = cship.weightCost(totalWeight);
//        if (shippingMethod.equals("REGULAR")) {
//            shipping = totalWeight * 5000;
//            if (shipping < 15000) shipping = 15000;
//        } else if (shippingMethod.equals("EXPRESS")) {
//            shipping = totalWeight * 10000;
//            if (shipping < 25000) shipping = 25000;
//        } else if (shippingMethod.equals("OVERNIGHT")) {
//            shipping = totalWeight * 20000;
//            if (shipping < 50000) shipping = 50000;
//        } else if (shippingMethod.equals("PICKUP")) {
//            shipping = 0;
//        }
//        if (couponCode != null && couponCode.equals("FREESHIP")) {
//            shipping = 0;
//        }
        double tax = (subtotal - discount) * 0.11;
        double total = subtotal - discount + shipping + tax;
        IPayment payment = cart.getPayment();
        if (payment == null){
            logger.log("ERROR: Please add payment method");
            return null;
        }
        boolean paymentSuccess = cart.getPayment().processPayment(customer, total);

        if (!paymentSuccess) {
            for (OrderItem item : order.getItems()) {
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

        order.setSubtotal(subtotal);
        order.setDiscount(discount);
        order.setShipping(shipping);
        order.setTax(tax);
        order.setTotal(total);
        order.setPaymentType(cart.getPayment());
        order.setShippingMethod(cart.getShipping());
        order.setCouponCode(cart.getCoupon());
        order.setStatus("PAID");
        order.setGift(!cart.getGiftMessage().isEmpty());
        order.setGiftMessage(cart.getGiftMessage());

        customer.setTotalSpent(customer.getTotalSpent() + total);
        customer.addHistory(order.getOrderId());

        orders.add(order);

        emailService.sendOrderConfirmation(customer, order);

        logger.log("Order created: " + order.getOrderId() + " for " + customer.getName());
        return order;
    }
    public Order findOrder(int orderId) {
        for (Order o : orders) {
            if (o.getOrderId() == orderId) return o;
        }
        return null;
    }

    public boolean cancelOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            logger.log("Order not found: " + orderId);
            return false;
        }
        if (order.getStatus().equals("SHIPPED") || order.getStatus().equals("DELIVERED")) {
            logger.log("Cannot cancel order in status: " + order.getStatus());
            return false;
        }

        for (OrderItem item : order.getItems()) {
            Product p =  inventory.findById(item.productId);
            if (p != null) {
                p.setStockQuantity(p.getStockQuantity() + item.quantity);
            }
        }

        Customer c = customerManager.findCustomer(order.getCustomerId());
        if (c != null) {
            c.setTotalSpent(c.getTotalSpent() - order.getTotal());
        }

        order.setStatus("CANCELLED");
        logger.log("Order cancelled: " + orderId);
        return true;
    }

    public boolean shipOrder(int orderId, String trackingNumber) {
        Order order = findOrder(orderId);
        if (order == null) return false;
        if (!order.getStatus().equals("PAID")) {
            logger.log("Order not in PAID status: " + orderId);
            return false;
        }
        order.setStatus("SHIPPED");
        order.setTrackingNumber(trackingNumber);
        order.setShippedDate(new java.util.Date());
        Customer c = customerManager.findCustomer(order.getCustomerId());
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
            if (o.getCustomerId() == customerId && !o.getStatus().equals("CANCELLED")) {
                total += o.getTotal();
            }
        }
        return total;
    }

}
