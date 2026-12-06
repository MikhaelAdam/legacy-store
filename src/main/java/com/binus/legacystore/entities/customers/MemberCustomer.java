package com.binus.legacystore.entities.customers;

import com.binus.legacystore.entities.Customer;

import static java.lang.Math.floor;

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

    @Override
    public double earnablePoints(double finalTotal) {
        return floor(finalTotal/10000 * 1.5);
    }

}
