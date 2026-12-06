package com.binus.legacystore.helpers;

import com.binus.legacystore.entities.Cart;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.ICoupon;
import com.binus.legacystore.params.OrderResult;

public class OrderQuery {
    public static double queryTax(OrderResult result, double discount) {
        return (result.subtotal() - discount) * 0.11;
    }

    public static double queryDiscount(Customer customer, OrderResult result, ICoupon coupon) {
        return customer.getDiscount(result.subtotal()) +
                (coupon != null ? coupon.applyCoupon(result.subtotal(), customer) : 0);
    }

    public static double queryShipping(Cart cart, OrderResult result){
        return cart.getShipping().weightCost(result.totalWeight());
    }

}
