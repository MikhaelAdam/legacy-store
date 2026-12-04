package com.binus.legacystore.state.impl;

import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.state.OrderState;

public class ShippedStatus implements OrderState {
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
        logger.log("Cannot cancel order in status: " + order.getStatus());
    }

    @Override
    public void deliver(Order order) {
        logger.log("Delivering order...");
        logger.log("Order has been delivered: "+ order.getOrderId() +"\n");
        order.setStatus(new DeliveredStatus());
    }

    @Override
    public double total(Order order) {
        return order.getTotal();
    }

    @Override
    public String asString() {
        return "SHIPPED";
    }

}
