package com.binus.legacystore.entities.coupon;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.ICoupon;

public class Corporate5Coupon implements ICoupon {
    @Override
    public double applyCoupon(double subtotal, Customer customer) {
        if (customer.getName().equalsIgnoreCase("CORPORATE")) {
            return subtotal * 0.05;
        }
        return 0;
    }

    @Override
    public String getCode() {
        return "CORPORATE5";
    }
}
