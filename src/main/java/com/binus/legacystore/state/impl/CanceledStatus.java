package com.binus.legacystore.state.impl;

import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.state.OrderState;

public class CanceledStatus implements OrderState {
    private final Logger logger = new Logger("[ORDER]");
    @Override
    public void pay(Order order) {
        logger.log("Order not in PAID status: " + order.getOrderId());
    }

    @Override
    public void ship(Order order) {
        logger.log("Order not in PAID status: " + order.getOrderId());

    }

    @Override
    public void cancel(Order order) {
        logger.log("Order is already cancelled: " + order.getOrderId());
    }

    @Override
    public void deliver(Order order) {
        logger.log("Order is already cancelled: " + order.getOrderId());
    }

    @Override
    public double total(Order order) {
        return 0;
    }

    @Override
    public String asString() {
        return "CANCELED";
    }

}
