package com.binus.legacystore.entities.coupon;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.ICoupon;

public class VIPOnlyCoupon implements ICoupon {
    @Override
    public double applyCoupon(double subtotal, Customer customer) {
        if (customer.getLabel().equalsIgnoreCase("VIP")) {
            return subtotal * 0.25;
        }
        return 0;
    }

    @Override
    public String getCode() {
        return "VIPONLY";
    }
}
