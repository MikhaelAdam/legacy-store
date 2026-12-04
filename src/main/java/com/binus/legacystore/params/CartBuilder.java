package com.binus.legacystore.params;

import com.binus.legacystore.entities.*;
import com.binus.legacystore.entities.shipping.NormalShipping;
import com.binus.legacystore.managers.CustomerManager;
import com.binus.legacystore.managers.InventoryManager;

import java.util.HashMap;

public class CartBuilder {
    private Customer customer;
    private HashMap<Product, Integer> items = new HashMap<>();
    private ICoupon coupon;
    private Shipping shipping = new NormalShipping();
    private IPayment payment;
    private String giftMessage;
    private final CustomerManager customerManager = CustomerManager.getInstance();
    private final InventoryManager inventoryManager = InventoryManager.getInstance();
    private long pointsToRedeem = 0;
    public CartBuilder setCustomer(int customerId) {
        this.customer = customerManager.findCustomer(customerId);
        return this;
    }

    public CartBuilder setCustomer(Customer customer) {
        this.customer = customer;
        return this;
    }

    public CartBuilder addItem(Product product, Integer total) {
        items.put(product, total);
        return this;
    }

    public CartBuilder addItem(int productId, Integer total) {
        items.put(inventoryManager.findById(productId), total);
        return this;
    }
    public CartBuilder addItem(String name, Integer total) {
        items.put(inventoryManager.findByName(name), total);
        return this;
    }

    public CartBuilder removeItem(Product product) {
        items.remove(product);
        return this;
    }

    public CartBuilder removeItem(int productId) {
        items.remove(inventoryManager.findById(productId));
        return this;
    }

    public CartBuilder setCoupon(ICoupon coupon) {
        this.coupon = coupon;
        return this;
    }

    public CartBuilder setShipping(Shipping shipping) {
        this.shipping = shipping;
        return this;
    }

    public CartBuilder setPayment(IPayment payment) {
        this.payment = payment;
        return this;
    }

    public CartBuilder setGiftMessage(String giftMessage) {
        this.giftMessage = giftMessage;
        return this;
    }

    public CartBuilder redeemPoints(long pointsToRedeem){
        this.pointsToRedeem = pointsToRedeem;
        return this;
    }

    public Cart createCart() {
        return new Cart(customer, items, coupon, shipping, payment, giftMessage, pointsToRedeem);
    }
}