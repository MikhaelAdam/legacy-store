package com.binus.legacystore.entities;

public abstract class Shipping {
    private String originCity;
    private String destCity;
    private String destCountry;
    private boolean expedited;
    private boolean insurance;
    private double declaredValue;

    public void setOrigin(String city){
        this.originCity = city;
    }
    public void setDest(String city, String country){
        this.destCity = city;
        this.destCountry = country;
    }

    public abstract double weightCost(double totalWeight);
    protected abstract String getShipping();

    public boolean isExpedited() {
        return expedited;
    }

    public void setExpedited(boolean expedited) {
        this.expedited = expedited;
    }

    public String getDestCountry() {
        return destCountry;
    }

    public String getDestCity() {
        return destCity;
    }

    public String getOriginCity() {
        return originCity;
    }

    public boolean isInsurance() {
        return insurance;
    }

    public void setInsurance(boolean insurance) {
        this.insurance = insurance;
    }

    public double getDeclaredValue() {
        return declaredValue;
    }

    public void setDeclaredValue(double declaredValue) {
        this.declaredValue = declaredValue;
    }
}
