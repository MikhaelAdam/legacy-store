package com.binus.legacystore.template;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;

import java.util.List;

public abstract class ReportGenerator {
    public final String generate(List<Order> orders, List<Customer> customers){
        return createHeader(orders, customers) + createBody(orders, customers);
    }
    protected abstract String createHeader(List<Order> orders, List<Customer> customers);
    protected abstract String createBody(List<Order> orders, List<Customer> customers);
}
