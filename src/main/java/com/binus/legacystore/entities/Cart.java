package com.binus.legacystore.entities;

import java.util.HashMap;


public class Cart {
    private Customer customer = null;
    private HashMap<Product, Integer> items;
    private ICoupon coupon;
    private IShipping shipping;
    private IPayment payment;
    private boolean isGift;
    private String giftMessage;

    public Cart(Customer customer, HashMap<Product, Integer> items, ICoupon coupon, IShipping shipping, IPayment payment, String giftMessage) {
        this.customer = customer;
        this.items = items;
        this.coupon = coupon;
        this.shipping = shipping;
        this.payment = payment;
        this.giftMessage = giftMessage;
        this.isGift = !giftMessage.isEmpty();
    }
}
