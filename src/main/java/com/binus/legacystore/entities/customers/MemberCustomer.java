package com.binus.legacystore.entities.customers;

import com.binus.legacystore.entities.Customer;

public class MemberCustomer extends Customer {
    public MemberCustomer() {
    }

    public MemberCustomer(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public double getDiscount(double subtotal) {
        return subtotal * 0.05;
    }

    @Override
    public String getLabel() {
        return "MEMBER";
    }
}
