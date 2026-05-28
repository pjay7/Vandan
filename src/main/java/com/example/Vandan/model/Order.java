package com.example.Vandan.model;

public class Order {
    private String name;
    private String contact;
    private String email;
    private String address;
    private String city;
    private String pincode;
    private int quantity;
    private String packagingType; // "plastic" or "tin"
    private String notes;

    public Order() {
        this.quantity = 1;
        this.packagingType = "plastic";
    }

    public Order(String name, String contact, String email, String address, String city, String pincode, int quantity, String packagingType, String notes) {
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.address = address;
        this.city = city;
        this.pincode = pincode;
        this.quantity = quantity;
        this.packagingType = packagingType;
        this.notes = notes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getPackagingType() {
        return packagingType;
    }

    public void setPackagingType(String packagingType) {
        this.packagingType = packagingType;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
