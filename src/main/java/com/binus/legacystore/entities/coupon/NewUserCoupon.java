package com.binus.legacystore.entities.coupon;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.ICoupon;

public class NewUserCoupon implements ICoupon {
    @Override
    public double applyCoupon(double subtotal, Customer customer) {
        if (customer.getYearJoined() == java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)) {
            return subtotal * 0.15;
        }
        return 0;
    }

    @Override
    public String getCode() {
        return "NEWUSER";
    }
}
