package com.binus.legacystore.managers;

import com.binus.legacystore.*;
import com.binus.legacystore.entities.*;
import com.binus.legacystore.helpers.LoyaltyCalculator;
import com.binus.legacystore.helpers.PaymentProcessor;
import com.binus.legacystore.params.OrderResult;

import java.util.ArrayList;
import java.util.List;

import static com.binus.legacystore.helpers.OrderQuery.queryDiscount;
import static com.binus.legacystore.helpers.OrderQuery.queryTax;
import static com.binus.legacystore.helpers.OrderQuery.queryShipping;

public class OrderManager {

    public List<Order> orders = new ArrayList<>();

    private int nextOrderId = 1001;

    private final EmailService emailService = new EmailService();
    private final Logger logger = new Logger("[ORDER]");
    private static volatile OrderManager instance;
    private final CustomerManager customerManager = CustomerManager.getInstance();
    private final InventoryManager inventory = InventoryManager.getInstance();
    private final LoyaltyPointsManager pointsManager = LoyaltyPointsManager.getInstance();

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
            logger.log("ERROR: Customer not found");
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

        OrderResult result = OrderResult.getOrderResult(cart, order);

        if (order.getItems().isEmpty()) {
            logger.log("ERROR: No valid items in order");
            return null;
        }
        double finalTotal = queryTotal(cart, result);

        boolean paymentSuccess = PaymentProcessor.processPayment(cart.getPayment(), customer, finalTotal);

        if (paymentUnsuccessful(paymentSuccess, order)) return null;

        addOrder(cart, order, result);

        customer.setTotalSpent(customer.getTotalSpent() + finalTotal);
        customer.addHistory(order.getOrderId());

        emailService.sendOrderConfirmation(customer, order);

        logger.log("Order created: " + order.getOrderId() + " for " + customer.getName());
        return order;
    }

    private boolean paymentUnsuccessful(boolean paymentSuccess, Order order) {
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



    private void addOrder(Cart cart, Order order, OrderResult result) {
        order.setSubtotal(result.subtotal());
        order.setDiscount(queryDiscount(cart.getCustomer(), result, cart.getCoupon()));
        order.setShipping(queryShipping(cart, result));
        order.setTax(queryTax(result, queryDiscount(cart.getCustomer(), result, cart.getCoupon())));
        order.setTotal(queryTotal(cart, result));
        order.setPaymentType(cart.getPayment());
        order.setShippingMethod(cart.getShipping());
        order.setCouponCode(cart.getCoupon());
        order.setPointsToRedeem(LoyaltyCalculator.redeemablePoints(cart.getRedeemedPoints(), order.getTotal()));
        order.setGiftMessage(cart.getGiftMessage());
        order.setRedeemedTotal(order.getTotal() - (LoyaltyCalculator.redeemablePoints(order.getPointsToRedeem(), order.getTotal()) * 100));
        order.pay();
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

        order.cancel();
        logger.log("Order cancelled: " + orderId);
        return true;
    }

    public boolean shipOrder(int orderId, String trackingNumber) {
        Order order = findOrder(orderId);
        if (order == null) return false;

        order.setTrackingNumber(trackingNumber);
        order.ship();
        Customer c = customerManager.findCustomer(order.getCustomerId());
        if (c != null) {
            emailService.sendShipmentNotification(c, order);
        }
        order.deliver();
        emailService.sendDeliveryNotification(c, order);
        return true;
    }


    public ArrayList<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

}
