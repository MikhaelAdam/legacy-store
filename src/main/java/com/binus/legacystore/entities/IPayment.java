package com.binus.legacystore.entities;

public interface IPayment {
    boolean processPayment(Customer customer, double amount);
    String getPayment();
    boolean refundPayment(Customer customer, double amount);
}
