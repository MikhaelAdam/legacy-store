package com.binus.legacystore.managers;

import com.binus.legacystore.*;
import com.binus.legacystore.entities.*;
import com.binus.legacystore.helpers.PaymentProcessor;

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

        if (cart.getShipping() == null){
            logger.log("ERROR: Please add shipping method");
            return null;
        }

        
        Order order = new Order();
        order.setOrderId(nextOrderId++);
        order.setCustomerId(customer.getId());

        OrderResult result = getOrderResult(cart, order);

        if (order.getItems().isEmpty()) {
            logger.log("ERROR: No valid items in order");
            return null;
        }

        double total = queryTotal(cart, result);

        boolean paymentSuccess = PaymentProcessor.processPayment(cart.getPayment(), customer, total);

        if (payUnsuccessful(paymentSuccess, order)) return null;

        addOrder(cart, order, result);

        customer.setTotalSpent(customer.getTotalSpent() + total);
        customer.addHistory(order.getOrderId());

        emailService.sendOrderConfirmation(customer, order);

        logger.log("Order created: " + order.getOrderId() + " for " + customer.getName());
        return order;
    }

    private boolean payUnsuccessful(boolean paymentSuccess, Order order) {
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
            return true;
        }
        return false;
    }

    private double queryTotal(Cart cart, OrderResult result) {
        return result.subtotal() -
                queryDiscount(cart.getCustomer(), result, cart.getCoupon()) +
                queryShipping(cart, result) +
                queryTax(result, queryDiscount(cart.getCustomer(), result, cart.getCoupon()));
    }

    private static double queryTax(OrderResult result, double discount) {
        return (result.subtotal() - discount) * 0.11;
    }

    private static double queryDiscount(Customer customer, OrderResult result, ICoupon coupon) {
        return customer.getDiscount(result.subtotal()) + (coupon != null ? coupon.applyCoupon(result.subtotal(), customer) : 0);
    }

    private double queryShipping(Cart cart, OrderResult result){
        return cart.getShipping().weightCost(result.totalWeight());
    }

    private OrderResult getOrderResult(Cart cart, Order order) {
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
            order.addItem(item);

            subtotal += item.subtotal;
            totalWeight += product.getWeight() * quantity;

            product.setStockQuantity(product.getStockQuantity() - quantity);
        }
        return new OrderResult(subtotal, totalWeight);
    }

    private record OrderResult(double subtotal, double totalWeight) {
    }

    private void addOrder(Cart cart, Order order, OrderResult result) {
        order.setSubtotal(result.subtotal());
        order.setDiscount(queryDiscount(cart.getCustomer(), result, cart.getCoupon()));
        order.setShipping(queryShipping(cart, result));
        order.setTax(queryTax(result, queryDiscount(cart.getCustomer(), result, cart.getCoupon())));
        order.setTotal(queryTotal(cart, result));
        order.setPaymentType(cart.getPayment());
        order.setShippingMethod(cart.getShipping());
        order.setCouponCode(cart.getCoupon());
        order.setStatus("PAID");
        order.setGift(!cart.getGiftMessage().isEmpty());
        order.setGiftMessage(cart.getGiftMessage());
        orders.add(order);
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
