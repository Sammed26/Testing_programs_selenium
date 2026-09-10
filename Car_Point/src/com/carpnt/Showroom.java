package com.carpnt;

import java.util.ArrayList;

public class Showroom {

    private String showroomName;
    private Inventory inventory;
    private ArrayList<Customer> customers;

    public Showroom(String showroomName) {

        this.showroomName = showroomName;
        inventory = new Inventory();
        customers = new ArrayList<>();
    }

    // Register Customer

    public void registerCustomer(Customer customer) {

        customers.add(customer);

        System.out.println("Customer Registered Successfully.");
    }

    // Search Customer

    public Customer searchCustomer(String customerId) {

        for(Customer customer : customers) {

            if(customer.getCustomerId().equalsIgnoreCase(customerId)) {

                return customer;
            }
        }

        return null;
    }

    // Display Customers

    public void displayCustomers() {

        if(customers.isEmpty()) {

            System.out.println("No Customers Found.");
            return;
        }

        for(Customer customer : customers) {

            customer.displayCustomer();
        }
    }

    // Purchase Car

    public void purchaseCar(String customerId, String carNumber) {

        Customer customer = searchCustomer(customerId);

        if(customer == null) {

            System.out.println("Customer Not Found.");
            return;
        }

        Car car = inventory.searchCar(carNumber);

        if(car == null) {

            System.out.println("Car Not Found.");
            return;
        }

        if(car.isSold()) {

            System.out.println("Car Already Sold.");
            return;
        }

        car.setSold(true);

        car.setOwner(customer);

        customer.purchaseCar(car);

        System.out.println("Car Purchased Successfully.");
    }

    // Search Car

    public void searchCar(String carNumber) {

        Car car = inventory.searchCar(carNumber);

        if(car == null) {

            System.out.println("Car Not Found.");
            return;
        }

        car.displayDetails();
    }

    // Customer Purchase History

    public void displayCustomerCars(String customerId) {

        Customer customer = searchCustomer(customerId);

        if(customer == null) {

            System.out.println("Customer Not Found.");
            return;
        }

        customer.displayPurchasedCars();
    }

    // Inventory Methods

    public Inventory getInventory() {

        return inventory;
    }

    public void displayInventory() {

        inventory.displayAllCars();
    }

    public void displayAvailableCars() {

        inventory.displayAvailableCars();
    }

    public void displaySoldCars() {

        inventory.displaySoldCars();
    }

    // Showroom Details

    public void displayShowroom() {

        System.out.println("\n========== SHOWROOM ==========");
        System.out.println("Name : " + showroomName);
        System.out.println("Total Cars : " + inventory.totalCars());
        System.out.println("Customers : " + customers.size());
    }
}
