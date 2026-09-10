package com.carpnt;

public abstract class Car {

    private String carNumber;
    private String brand;
    private String model;
    private String color;
    private double price;
    private boolean sold;
    private Customer owner;

    public Car(String carNumber,
               String brand,
               String model,
               String color,
               double price) {

        this.carNumber = carNumber;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
        this.sold = false;
        this.owner = null;
    }

    // Getters

    public String getCarNumber() {
        return carNumber;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public double getPrice() {
        return price;
    }

    public boolean isSold() {
        return sold;
    }

    public Customer getOwner() {
        return owner;
    }

    // Setters

    public void setPrice(double price) {
        this.price = price;
    }

    public void setSold(boolean sold) {
        this.sold = sold;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }

    // Abstract Method

    public abstract void displayDetails();
}
