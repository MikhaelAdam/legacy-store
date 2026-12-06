package com.binus.legacystore.state.impl;

import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.managers.CustomerManager;
import com.binus.legacystore.managers.LoyaltyPointsManager;
import com.binus.legacystore.state.OrderState;

public class PendingStatus implements OrderState {
    private final Logger logger = new Logger("[ORDER]");
    private final LoyaltyPointsManager pointsManager  = LoyaltyPointsManager.getInstance();
    @Override
    public void pay(Order order) {
        logger.log("Order is PAID: " + order.getOrderId());
        Customer c = CustomerManager.getInstance().findCustomer(order.getCustomerId());
        if (c.getLabel().equalsIgnoreCase("REGULER")){
            pointsManager.earnPoints(c, order.getSubtotal());
        }else {
            pointsManager.earnPoints(c, order.getTotal());
        }
        pointsManager.redeemPoints(c, order.getPointsToRedeem());
        order.setStatus(new PaidStatus());
    }

    @Override
    public void ship(Order order) {
        logger.log("Order not in PAID status: " + order.getOrderId());
    }

    @Override
    public void cancel(Order order) {
        logger.log("Order cancelled: " + order.getOrderId());
        order.setStatus(new CanceledStatus());
    }

    @Override
    public void deliver(Order order) {
        logger.log("Order is not shipped: " + order.getOrderId());
    }

    @Override
    public double total(Order order) {
        return order.getTotal();
    }

    @Override
    public String asString() {
        return "PENDING";
    }

}
