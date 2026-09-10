package com.carpnt;

import java.util.ArrayList;

public class Customer {

    private String customerId;
    private String customerName;
    private String phoneNumber;
    private String address;

    private ArrayList<Car> purchasedCars;

    public Customer(String customerId,
                    String customerName,
                    String phoneNumber,
                    String address) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.address = address;

        purchasedCars = new ArrayList<>();
    }

    // Getters

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public ArrayList<Car> getPurchasedCars() {
        return purchasedCars;
    }

    // Setters

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Purchase a Car

    public void purchaseCar(Car car) {

        purchasedCars.add(car);
    }

    // Display Customer Details

    public void displayCustomer() {

        System.out.println("\n========== CUSTOMER DETAILS ==========");
        System.out.println("Customer ID : " + customerId);
        System.out.println("Name        : " + customerName);
        System.out.println("Phone       : " + phoneNumber);
        System.out.println("Address     : " + address);
    }

    // Display Purchased Cars

    public void displayPurchasedCars() {

        System.out.println("\nCars Purchased by " + customerName);

        if (purchasedCars.isEmpty()) {

            System.out.println("No cars purchased.");
            return;
        }

        System.out.println("------------------------------------------");

        for (Car car : purchasedCars) {

            System.out.println("Car Number : " + car.getCarNumber());
            System.out.println("Brand      : " + car.getBrand());
            System.out.println("Model      : " + car.getModel());
            System.out.println("Price      : ₹" + car.getPrice());

            System.out.println("------------------------------------------");
        }
    }

}
