package com.binus.legacystore.entities;

public interface IPayment {
    boolean processPayment(Customer customer, double amount);
    String asString();
    boolean refundPayment(Customer customer, double amount);
}
