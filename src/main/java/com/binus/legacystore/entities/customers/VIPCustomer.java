package com.binus.legacystore.entities.customers;

import com.binus.legacystore.entities.Customer;

import static java.lang.Math.floor;

public class VIPCustomer extends Customer {
    public VIPCustomer() {
    }

    public VIPCustomer(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public double getDiscount(double subtotal) {
        if (subtotal > 1000000) {
            return subtotal * 0.15;
        }
        return subtotal * 0.10;
    }

    @Override
    public String getLabel() {
        return "VIP";
    }

    @Override
    public double earnablePoints(double finalTotal) {
        return floor(finalTotal/10000 * 2);
    }

}
