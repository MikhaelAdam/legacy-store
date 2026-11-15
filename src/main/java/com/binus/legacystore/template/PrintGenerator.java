package com.binus.legacystore.template;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;

public abstract class PrintGenerator {

    public final String generate(Order order, Customer customer){
        return createHeader(order, customer) + createBody(order, customer);
    }
    protected abstract String createHeader(Order order, Customer customer);
    protected abstract String createBody(Order order, Customer customer);
}
