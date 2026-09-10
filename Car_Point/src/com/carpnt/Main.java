package com.carpnt;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Showroom showroom = new Showroom("Sam Motors");

        int choice;

        do {

            System.out.println("\n========== SAM MOTORS ==========");
            System.out.println("1. Register Customer");
            System.out.println("2. Add Car");
            System.out.println("3. Display Inventory");
            System.out.println("4. Purchase Car");
            System.out.println("5. Search Car");
            System.out.println("6. Search Customer");
            System.out.println("7. Display Available Cars");
            System.out.println("8. Display Sold Cars");
            System.out.println("9. Display Customers");
            System.out.println("10. Exit");

            System.out.print("\nEnter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Customer ID : ");
                    String customerId = sc.nextLine();

                    System.out.print("Customer Name : ");
                    String name = sc.nextLine();

                    System.out.print("Phone : ");
                    String phone = sc.nextLine();

                    System.out.print("Address : ");
                    String address = sc.nextLine();

                    Customer customer = new Customer(
                            customerId,
                            name,
                            phone,
                            address);

                    showroom.registerCustomer(customer);

                    break;

                case 2:

                    System.out.println("\nSelect Car");

                    System.out.println("1. Thar");
                    System.out.println("2. Scorpio");
                    System.out.println("3. Fortuner");

                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Car Number : ");
                    String carNumber = sc.nextLine();

                    System.out.print("Color : ");
                    String color = sc.nextLine();

                    System.out.print("Price : ");
                    double price = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Variant : ");
                    String variant = sc.nextLine();

                    switch (type) {

                        case 1:

                            System.out.print("4 Wheel Drive (true/false) : ");

                            boolean drive = sc.nextBoolean();

                            showroom.getInventory().addCar(
                                    new Thar(
                                            carNumber,
                                            color,
                                            price,
                                            drive,
                                            variant));

                            break;

                        case 2:

                            System.out.print("Automatic (true/false) : ");

                            boolean automatic = sc.nextBoolean();

                            showroom.getInventory().addCar(
                                    new Scorpio(
                                            carNumber,
                                            color,
                                            price,
                                            automatic,
                                            variant));

                            break;

                        case 3:

                            System.out.print("4 Wheel Drive (true/false) : ");

                            boolean fourWheel = sc.nextBoolean();

                            showroom.getInventory().addCar(
                                    new Fortuner(
                                            carNumber,
                                            color,
                                            price,
                                            fourWheel,
                                            variant));

                            break;

                        default:

                            System.out.println("Invalid Car.");
                    }

                    break;

                case 3:

                    showroom.displayInventory();

                    break;

                case 4:

                    System.out.print("Customer ID : ");
                    String cid = sc.nextLine();

                    System.out.print("Car Number : ");
                    String cno = sc.nextLine();

                    showroom.purchaseCar(cid, cno);

                    break;

                case 5:

                    System.out.print("Car Number : ");
                    String number = sc.nextLine();

                    showroom.searchCar(number);

                    break;

                case 6:

                    System.out.print("Customer ID : ");

                    String id = sc.nextLine();

                    showroom.displayCustomerCars(id);

                    break;

                case 7:

                    showroom.displayAvailableCars();

                    break;

                case 8:

                    showroom.displaySoldCars();

                    break;

                case 9:

                    showroom.displayCustomers();

                    break;

                case 10:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        } while (choice != 10);

    }

}
