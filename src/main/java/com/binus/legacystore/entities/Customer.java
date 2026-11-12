package com.binus.legacystore.entities;

import java.util.ArrayList;
import java.util.List;

public abstract class Customer {

    private int id;
    private String name;
    private String email;
    private String phoneNumber;

    private String customerType;

    private String street;
    private String city;
    private String postalCode;
    private String country;

    private double totalSpent;
    private int yearJoined;
    private boolean isActive;

    private String notes;
    private String referralSource;

    private final List<Integer> orderHistory = new ArrayList<>();

    public Customer() {
    }

    public Customer(int id, String name, String email) {
        this.setId(id);
        this.setName(name);
        this.setEmail(email);
        this.setActive(true);
        this.setYearJoined(2024);
    }

    abstract public String getCustomerType();

    abstract public double getDiscount(double subtotal);

    abstract public void getPrint(StringBuilder sb);

    protected String getTaxId() {
        return "";
    }

    protected String getContactPerson() {
        return "";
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

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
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

    public void addHistory(Integer id) {
        orderHistory.add(id);
    }

    public ArrayList<Integer> getHistory() {
        return new ArrayList<>(orderHistory);
    }
}
