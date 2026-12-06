package com.binus.legacystore.entities.customers;

import com.binus.legacystore.entities.Customer;

import static java.lang.Math.floor;

public class CorporateCustomer extends Customer {

    private String taxId;
    private String contactPerson;

    public CorporateCustomer() {
    }

    public CorporateCustomer(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public double getDiscount(double subtotal) {
        if (subtotal > 5000000) {
            return subtotal * 0.12;
        }
        return subtotal * 0.08;
    }

    @Override
    public String getLabel() {
        return "CORPORATE";
    }

    @Override
    public double earnablePoints(double finalTotal) {
        return floor(finalTotal/10000 * 1.2);
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }
}
