package com.binus.legacystore.entities;

import java.util.ArrayList;
import java.util.List;

public abstract class Customer {
    private int id;
    private String name;
    private String email;
    private String phoneNumber;

    private String street;
    private String city;
    private String postalCode;
    private String country;

    private double totalSpent;
    private int yearJoined;
    private boolean isActive;

    private String notes;
    private String referralSource;

    private String taxId;
    private String contactPerson;

    private double loyaltyPoint = 0;
    private double previouslyEarnedPoint = 0;
    private double previouslyRedeemedPoint = 0;

    private final List<Integer> orderHistory = new ArrayList<>();

    public Customer() {
    }

    public double getDiscount(double subtotal) {
        return 0;
    }

    public Customer(int id, String name, String email) {
        this.setId(id);
        this.setName(name);
        this.setEmail(email);
        this.setActive(true);
        this.setYearJoined(2024);
    }

    public String getLabel() {
        return "UNKNOWN";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setLocation(String street, String city,String postalCode, String country){
        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
        this.country = country;
    }

    public void setAddress(String street, String city, String postalCode, String country){
        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
        this.country = country;
    }

    public String getStreet() {
        return street;
    }
    public String getCity() {
        return city;
    }
    public String getPostalCode() {
        return postalCode;
    }
    public String getCountry() {
        return country;
    }
    public double getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(double totalSpent) {
        this.totalSpent = totalSpent;
    }

    public int getYearJoined() {
        return yearJoined;
    }
    public void setYearJoined(int yearJoined) {
        this.yearJoined = yearJoined;
    }

    public boolean isActive() {
        return isActive;
    }
    public void setActive(boolean active) {
        isActive = active;
    }

    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getReferralSource() {
        return referralSource;
    }
    public void setReferralSource(String referralSource) {
        this.referralSource = referralSource;
    }

    public ArrayList<Integer> getOrderHistory() {
        return new ArrayList<>(orderHistory);
    }

    public void addHistory(Integer h) {
        orderHistory.add(h);
    }
    public void removeHistory(Integer h){
        orderHistory.remove(h);
    }

    public abstract double earnablePoints(double finalTotal);

    public double getLoyaltyPoint() {
        return loyaltyPoint;
    }

    public void reverseOrderPoints(double earnedPoints, double redeemedPoints) {
        if (earnedPoints < 0 || redeemedPoints < 0) {
            throw new IllegalArgumentException("Points cannot be negative");
        }
        loyaltyPoint += redeemedPoints - earnedPoints;
    }

    public void addPoints(double loyaltyPoint) {
        this.loyaltyPoint += loyaltyPoint;
        this.previouslyEarnedPoint = loyaltyPoint;
    }
    public void redeemPoints(double loyaltyPoint) {
        this.loyaltyPoint -= loyaltyPoint;
        this.previouslyRedeemedPoint = loyaltyPoint;
    }

    public double getPreviouslyEarnedPoint() {
        return previouslyEarnedPoint;
    }

    public double getPreviouslyRedeemedPoint() {
        return previouslyRedeemedPoint;
    }
}
