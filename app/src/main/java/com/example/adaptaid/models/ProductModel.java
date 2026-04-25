package com.example.adaptaid.models;

public class ProductModel {
    private int id;
    private String name;
    private String price;
    private int hospitalId;

    public ProductModel(int id, String name, String price, int hospitalId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.hospitalId = hospitalId;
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

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public int getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(int hospitalId) {
        this.hospitalId = hospitalId;
    }
}
