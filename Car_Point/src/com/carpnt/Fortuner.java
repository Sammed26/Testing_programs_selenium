package com.carpnt;

public class Fortuner extends Car {

    private boolean fourWheelDrive;
    private String variant;

    public Fortuner(String carNumber,
                     String color,
                     double price,
                     boolean fourWheelDrive,
                     String variant) {

        super(
                carNumber,
                "Toyota",
                "Fortuner",
                color,
                price
        );

        this.fourWheelDrive = fourWheelDrive;
        this.variant = variant;
    }

    public boolean isFourWheelDrive() {
        return fourWheelDrive;
    }

    public String getVariant() {
        return variant;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n========== CAR DETAILS ==========");
        System.out.println("Car Number      : " + getCarNumber());
        System.out.println("Brand           : " + getBrand());
        System.out.println("Model           : " + getModel());
        System.out.println("Color           : " + getColor());
        System.out.println("Variant         : " + variant);
        System.out.println("4x4             : " +
                (fourWheelDrive ? "Yes" : "No"));
        System.out.println("Price           : ₹" + getPrice());

        if (isSold()) {

            System.out.println("Status          : SOLD");
            System.out.println("Owner           : " + getOwner().getName());
            System.out.println("Customer ID     : " + getOwner().getCustomerId());

        } else {

            System.out.println("Status          : AVAILABLE");
        }

        System.out.println("===============================");
    }
}
