package com.binus.legacystore.params;

public class CustomerBuilder {
    private int id;
    private String name;
    private String email;
    private String phoneNumber;
    private String street;
    private String city;
    private String postalCode;
    private String country;
    private String notes;
    private String referralSource;
    private String taxId = "";
    private String contactPerson= "";

    public CustomerBuilder setId(int id) {
        this.id = id;
        return this;
    }
    public CustomerBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public CustomerBuilder setEmail(String email) {
        this.email = email;
        return this;
    }

    public CustomerBuilder setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public CustomerBuilder setStreet(String street) {
        this.street = street;
        return this;
    }

    public CustomerBuilder setCity(String city) {
        this.city = city;
        return this;
    }

    public CustomerBuilder setPostalCode(String postalCode) {
        this.postalCode = postalCode;
        return this;
    }

    public CustomerBuilder setCountry(String country) {
        this.country = country;
        return this;
    }

    public CustomerBuilder setNotes(String notes) {
        this.notes = notes;
        return this;
    }

    public CustomerBuilder setReferralSource(String referralSource) {
        this.referralSource = referralSource;
        return this;
    }

    public CustomerBuilder setCorpInfo(String taxId, String contactPerson){
        this.taxId = taxId;
        this.contactPerson = contactPerson;
        return this;
    }

    public CustomerBuilder setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    public CustomerBuilder setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
        return this;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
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

    public String getNotes() {
        return notes;
    }

    public String getReferralSource() {
        return referralSource;
    }

    public String getTaxId() {
        return taxId;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public int getId() {
        return id;
    }


}