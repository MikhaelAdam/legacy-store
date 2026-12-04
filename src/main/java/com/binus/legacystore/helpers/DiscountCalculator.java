package com.binus.legacystore.helpers;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.ICoupon;

public class DiscountCalculator {

    public double calculateCouponDiscount(Customer customer, double subtotal, ICoupon couponCode) {
        if (couponCode == null ) return 0;
        return couponCode.applyCoupon(subtotal, customer);
    }

    public double calculateTotalDiscount(Customer customer, double subtotal, ICoupon couponCode) {
        return customer.getDiscount(subtotal)
             + calculateCouponDiscount(customer, subtotal, couponCode);
    }

    public double calculatePoints(long points, double subtotal){
        return 0;
    }
}
