package com.binus.legacystore.entities.coupon;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.ICoupon;

public class FreeshipCoupon implements ICoupon {
    @Override
    public double applyCoupon(double subtotal, Customer customer) {
        return 0;
    }

    @Override
    public String getCode() {
        return "FREESHIP";
    }
}
