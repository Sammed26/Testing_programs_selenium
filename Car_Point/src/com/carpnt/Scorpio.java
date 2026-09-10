package com.carpnt;

public class Scorpio extends Car {

    private boolean automatic;
    private String variant;

    public Scorpio(String carNumber,
                    String color,
                    double price,
                    boolean automatic,
                    String variant) {

        super(
                carNumber,
                "Mahindra",
                "Scorpio",
                color,
                price
        );

        this.automatic = automatic;
        this.variant = variant;
    }

    public boolean isAutomatic() {
        return automatic;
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
        System.out.println("Transmission    : " +
                (automatic ? "Automatic" : "Manual"));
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
