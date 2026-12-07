package com.binus.legacystore.entities;

import com.binus.legacystore.state.OrderState;
import com.binus.legacystore.state.impl.PendingStatus;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {

    private int orderId;
    private int customerId;
    private Date orderDate;

    private final List<OrderItem> items = new ArrayList<>();

    private double subtotal;
    private double discount;
    private double shipping;
    private double tax;
    private double total;
    private double redeemedTotal;

    private IPayment paymentType;
    private Shipping shippingMethod;
    private OrderState status;

    private boolean isGift = false;
    private String giftMessage;
    private String giftWrapType;

    private String trackingNumber;
    private Date shippedDate;
    private Date deliveredDate;

    private ICoupon couponCode;

    private String salesPersonId;
    private String internalNotes;

    private double pointsEarned;
    private double pointsToRedeem = 0;

    public Order() {
        this.setOrderDate(new Date());
        this.setStatus(new PendingStatus());
    }

    public void pay(){
        status.pay(this);
    }

    public void ship() { status.ship(this);}

    public void cancel() {status.cancel(this);}

    public void deliver() {status.deliver(this);}

    public int getOrderId() {
        return orderId;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getCustomerId() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public Date getOrderDate() {
        return orderDate;
    }
    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }
    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double getSubtotal() {
        return subtotal;
    }
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getDiscount() {
        return discount;
    }
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getShipping() {
        return shipping;
    }
    public void setShipping(double shipping) {
        this.shipping = shipping;
    }

    public double getTax() {
        return tax;
    }
    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getTotal() {
        return total;
    }
    public void setTotal(double total) {
        this.total = total;
    }

    public IPayment getPaymentType() {
        return paymentType;
    }
    public void setPaymentType(IPayment paymentType) {
        this.paymentType = paymentType;
    }

    public Shipping getShippingMethod() {
        return shippingMethod;
    }
    public void setShippingMethod(Shipping shippingMethod) {
        this.shippingMethod = shippingMethod;
    }

    public OrderState getStatus() {
        return status;
    }
    public void setStatus(OrderState status) {
        this.status = status;
    }

    public boolean isGift() {
        return isGift;
    }

    public String getGiftMessage() {
        return giftMessage;
    }
    public void setGiftMessage(String giftMessage) {
        this.isGift = !(giftMessage == null || giftMessage.isEmpty());
        this.giftMessage = giftMessage;
    }

    public String getGiftWrapType() {
        return giftWrapType;
    }
    public void setGiftWrapType(String giftWrapType) {
        this.giftWrapType = giftWrapType;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }
    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public Date getShippedDate() {
        return shippedDate;
    }
    public void setShippedDate(Date shippedDate) {
        this.shippedDate = shippedDate;
    }

    public Date getDeliveredDate() {
        return deliveredDate;
    }
    public void setDeliveredDate(Date deliveredDate) {
        this.deliveredDate = deliveredDate;
    }

    public ICoupon getCouponCode() {
        return couponCode;
    }
    public void setCouponCode(ICoupon couponCode) {
        this.couponCode = couponCode;
    }

    public String getSalesPersonId() {
        return salesPersonId;
    }
    public void setSalesPersonId(String salesPersonId) {
        this.salesPersonId = salesPersonId;
    }

    public String getInternalNotes() {
        return internalNotes;
    }
    public void setInternalNotes(String internalNotes) {
        this.internalNotes = internalNotes;
    }


    public double getPointsToRedeem() {
        return pointsToRedeem;
    }
    public void setPointsToRedeem(double pointsToRedeem) {
        this.pointsToRedeem = pointsToRedeem;
    }

    public double getPointsEarned() {
        return pointsEarned;
    }
    public void setPointsEarned(double pointsEarned) {
        this.pointsEarned = pointsEarned;
    }

    public double getRedeemedTotal() {
        return redeemedTotal;
    }
    public void setRedeemedTotal(double redeemedTotal) {
        this.redeemedTotal = redeemedTotal;
    }
}
