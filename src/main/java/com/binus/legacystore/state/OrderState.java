package com.binus.legacystore.state;

import com.binus.legacystore.entities.Order;

public interface OrderState {
    void pay(Order order);
    void ship(Order order);
    void cancel(Order order);
    void deliver(Order order);
    double total(Order order);
    String asString();
}
