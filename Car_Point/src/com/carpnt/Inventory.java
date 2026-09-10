package com.carpnt;

import java.util.ArrayList;

public class Inventory {

    private ArrayList<Car> cars;

    public Inventory() {
        cars = new ArrayList<>();
    }

    // Add Car

    public void addCar(Car car) {

        cars.add(car);
        System.out.println("Car added successfully.");
    }

    // Remove Car

    public void removeCar(String carNumber) {

        Car car = searchCar(carNumber);

        if (car == null) {

            System.out.println("Car not found.");
            return;
        }

        if (car.isSold()) {

            System.out.println("Sold cars cannot be removed.");
            return;
        }

        cars.remove(car);

        System.out.println("Car removed successfully.");
    }

    // Search Car

    public Car searchCar(String carNumber) {

        for (Car car : cars) {

            if (car.getCarNumber().equalsIgnoreCase(carNumber)) {

                return car;
            }
        }

        return null;
    }

    // Display All Cars

    public void displayAllCars() {

        if (cars.isEmpty()) {

            System.out.println("Inventory is empty.");
            return;
        }

        for (Car car : cars) {

            car.displayDetails();
        }
    }

    // Display Available Cars

    public void displayAvailableCars() {

        boolean found = false;

        for (Car car : cars) {

            if (car.isSold() == false) {

                car.displayDetails();
                found = true;
            }
        }

        if (!found) {

            System.out.println("No available cars.");
        }
    }

    // Display Sold Cars

    public void displaySoldCars() {

        boolean found = false;

        for (Car car : cars) {

            if (car.isSold()) {

                car.displayDetails();
                found = true;
            }
        }

        if (!found) {

            System.out.println("No sold cars.");
        }
    }

    // Total Cars

    public int totalCars() {

        return cars.size();
    }

    // Getter

    public ArrayList<Car> getCars() {

        return cars;
    }

}
