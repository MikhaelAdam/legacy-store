package com.binus.legacystore;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.customers.CorporateCustomer;
import com.binus.legacystore.entities.customers.VIPCustomer;

public class DiscountCalculator {

    public double calculateCustomerDiscount(Customer customer, double subtotal) {
        return customer.getDiscount(subtotal);
    }

    public double calculateCouponDiscount(String couponCode, double subtotal, Customer customer) {
        if (couponCode == null || couponCode.isEmpty()) return 0;

        //Coupons can be its own class
        if (couponCode.equals("DISKON10")) {
            return subtotal * 0.10;
        } else if (couponCode.equals("DISKON20")) {
            return subtotal * 0.20;
        } else if (couponCode.equals("FREESHIP")) {
            return 0;
        } else if (couponCode.equals("NEWUSER")) {
            if (customer.getYearJoined() == java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)) {
                return subtotal * 0.15;
            }
            return 0;
        } else if (couponCode.equals("VIPONLY")) {
            if (customer instanceof VIPCustomer) {
                return subtotal * 0.25;
            }
            return 0;
        } else if (couponCode.equals("CORPORATE5")) {
            if (customer instanceof CorporateCustomer) {
                return subtotal * 0.05;
            }
            return 0;
        }
        return 0;
    }

    public double calculateTotalDiscount(Customer customer, double subtotal, String couponCode) {
        return calculateCustomerDiscount(customer, subtotal)
             + calculateCouponDiscount(couponCode, subtotal, customer);
    }

    public boolean isCouponValid(String couponCode) {
        if (couponCode == null) return false;
        return couponCode.equals("DISKON10") || couponCode.equals("DISKON20")
            || couponCode.equals("FREESHIP") || couponCode.equals("NEWUSER")
            || couponCode.equals("VIPONLY") || couponCode.equals("CORPORATE5");
    }
}
