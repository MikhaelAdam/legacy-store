package com.binus.legacystore.entities.customers;

import com.binus.legacystore.entities.Customer;

import static java.lang.Math.floor;

public class RegulerCustomer extends Customer {

    public RegulerCustomer() {
    }

    public RegulerCustomer(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public double getDiscount(double subtotal) {
        return super.getDiscount(subtotal);
    }

    @Override
    public String getLabel() {
            return "REGULER";
    }

    @Override
    public double earnablePoints(double finalTotal) {
        return floor(finalTotal/10000 * 1);
    }

}
