package com.binus.legacystore.entities;

public interface IPayment {
    boolean processPayment(Customer customer, double amount);
    String asString();
    boolean refundPayment(int customerID, double amount);
}
