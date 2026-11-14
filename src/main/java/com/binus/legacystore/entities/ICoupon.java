package com.binus.legacystore.entities;

public interface ICoupon {
    double applyCoupon(double subtotal, Customer customer);
    String getCode();
}
