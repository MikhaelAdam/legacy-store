package com.binus.legacystore.state.impl;

import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.helpers.PaymentProcessor;
import com.binus.legacystore.managers.CustomerManager;
import com.binus.legacystore.managers.LoyaltyPointsManager;
import com.binus.legacystore.state.OrderState;

public class PaidStatus implements OrderState {
    private final Logger logger = new Logger("[ORDER]");
    private final LoyaltyPointsManager pointsManager = LoyaltyPointsManager.getInstance();
    private final CustomerManager customerManager = CustomerManager.getInstance();
    @Override
    public void pay(Order order) {
        logger.log("Order not in PAID status: " + order.getOrderId());
    }

    @Override
    public void ship(Order order) {
        logger.log("Order is shipped: " + order.getOrderId());
        order.setShippedDate(new java.util.Date());
        order.setStatus(new ShippedStatus());
    }

    @Override
    public void cancel(Order order) {
        logger.log("Order cancelled: " + order.getOrderId());
        if (!PaymentProcessor.refundPayment(order.getPaymentType(), order.getCustomerId(), order.getRedeemedTotal())){
            logger.log("Order cant be refunded");
        }
        pointsManager.cancelRedemption(
                customerManager.findCustomer(order.getCustomerId()),
                order.getPointsEarned(),
                order.getPointsToRedeem());
        order.setStatus(new CanceledStatus());
    }

    @Override
    public void deliver(Order order) {
        logger.log("Order is not shipped: "+ order.getOrderId());
    }

    @Override
    public double total(Order order) {
        return order.getTotal();
    }

    @Override
    public String asString() {
        return "PAID";
    }

}
