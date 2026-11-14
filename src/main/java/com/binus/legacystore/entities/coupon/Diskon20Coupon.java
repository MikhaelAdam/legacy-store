package com.binus.legacystore.entities.coupon;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.ICoupon;

public class Diskon20Coupon implements ICoupon {
    @Override
    public double applyCoupon(double subtotal, Customer customer) {
        return subtotal * 0.20;
    }

    @Override
    public String getCode() {
        return "DISKON20";
    }
}
