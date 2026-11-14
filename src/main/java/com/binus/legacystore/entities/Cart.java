package com.binus.legacystore.entities;

import java.util.HashMap;


public class Cart {
    private Customer customer = null;
    private final HashMap<Product, Integer> items;
    private final ICoupon coupon;
    private final Shipping shipping;
    private final IPayment payment;
    private final boolean isGift;
    private final String giftMessage;

    public Cart(Customer customer, HashMap<Product, Integer> items, ICoupon coupon, Shipping shipping, IPayment payment, String giftMessage) {
        this.customer = customer;
        this.items = items;
        this.coupon = coupon;
        this.shipping = shipping;
        this.payment = payment;
        this.giftMessage = giftMessage;
        this.isGift = !(giftMessage.isBlank());
    }

    public Customer getCustomer() {
        return customer;
    }

    public HashMap<Product, Integer> getItems() {
        return new HashMap<>(items);
    }

    public ICoupon getCoupon() {
        return coupon;
    }

    public Shipping getShipping() {
        return shipping;
    }

    public IPayment getPayment() {
        return payment;
    }

    public boolean isGift() {
        return isGift;
    }

    public String getGiftMessage() {
        return giftMessage;
    }
}
