package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    public static Scanner input = new Scanner(System.in);
    private static Dealership dealership;
    private static ContractFileManager contractFileManager = new ContractFileManager();

    public static void display() {
        DealershipFileManager fileManager = new DealershipFileManager();

        dealership = fileManager.getDealership();

        boolean running = true;


        while (running) {

            System.out.println();
            System.out.println("Welcome to " + dealership.getName());
            System.out.println("1 - Find vehicles within a price range");
            System.out.println("2 - Find vehicles by make / model");
            System.out.println("3 - Find vehicles by year range");
            System.out.println("4 - Find vehicles by color");
            System.out.println("5 - Find vehicles by mileage range");
            System.out.println("6 - Find vehicles by type");
            System.out.println("7 - List ALL vehicles");
            System.out.println("8 - Add a vehicle");
            System.out.println("9 - Remove a vehicle");
            System.out.println("10 - Sell a vehicle");
            System.out.println("11 - Lease a vehicle");
            System.out.println("99 - Quit");

            System.out.print("Choose an option: ");

            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    processGetByPriceRequest();
                    break;

                case "2":
                    processGetByMakeModelRequest();
                    break;

                case "3":
                    processGetByYearRequest();
                    break;

                case "4":
                    processGetByColorRequest();
                    break;

                case "5":
                    processGetByMileageRequest();
                    break;

                case "6":
                    processGetByVehicleTypeRequest();
                    break;

                case "7":
                    processAllVehiclesRequest();
                    break;

                case "8":
                    processAddVehicleRequest();
                    break;

                case "9":
                    processRemoveVehicleRequest();
                    break;

                case "10":
                    processSellVehicleRequest();
                    break;

                case "11":
                    processLeaseVehicleRequest();
                    break;

                case "99":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;

            }
        }
    }

    private static void displayVehicles(ArrayList<Vehicle> vehicles) {

        if (vehicles == null || vehicles.isEmpty()) {

            System.out.println("No vehicles found.");
            return;
        }

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle);
        }
    }

    private static void processAllVehiclesRequest() {

        ArrayList<Vehicle> vehicles = dealership.getAllVehicles();

        displayVehicles(vehicles);
    }

    private static void processGetByPriceRequest() {
        System.out.println("Option not finished yet.");
    }

    private static void processGetByMakeModelRequest() {
        System.out.println("Option not finished yet.");
    }

    private static void processGetByYearRequest() {
        System.out.println("Option not finished yet.");
    }

    private static void processGetByColorRequest() {
        System.out.println("Option not finished yet.");
    }

    private static void processGetByMileageRequest() {
        System.out.println("Option not finished yet.");
    }

    private static void processGetByVehicleTypeRequest() {
        System.out.println("Option not finished yet.");
    }

    private static void processAddVehicleRequest() {
        System.out.println("Option not finished yet.");
    }

    private static void processRemoveVehicleRequest() {
        System.out.println("Option not finished yet.");
    }
private static void processSellVehicleRequest() {
        System.out.println("\n--- Available Vehicles ---");
        displayVehicles(dealership.getAllVehicles());

        System.out.print("Enter the VIN of the vehicle to sell: ");
        int vin = Integer.parseInt(input.nextLine());

        Vehicle vehicle = findVehicleByVin(vin);
        if (vehicle == null) {
            System.out.println("Vehicle with that VIN not found.");
            return;
        }

        System.out.print("Enter today's date (YYYYMMDD): ");
        String date = input.nextLine();

        System.out.print("Enter customer name: ");
        String name = input.nextLine();

        System.out.print("Enter customer email: ");
        String email = input.nextLine();

        System.out.print("Does the customer want to finance? (yes/no): ");
        boolean wantsFinance = input.nextLine().equalsIgnoreCase("yes");

        SalesContract contract = new SalesContract(date, name, email, vehicle, wantsFinance);
        contractFileManager.saveContract(contract);
        dealership.removeVehicle(vehicle);

        System.out.printf("Sale complete! Total price: $%.2f%n", contract.getTotalPrice());
        if (wantsFinance) {
            System.out.printf("Monthly payment: $%.2f%n", contract.getMonthlyPayment());
        }
    }

    private static void processLeaseVehicleRequest() {
        System.out.println("\n--- Available Vehicles ---");
        displayVehicles(dealership.getAllVehicles());

        System.out.print("Enter the VIN of the vehicle to lease: ");
        int vin = Integer.parseInt(input.nextLine());

        Vehicle vehicle = findVehicleByVin(vin);
        if (vehicle == null) {
            System.out.println("Vehicle with that VIN not found.");
            return;
        }

        System.out.print("Enter today's date (YYYYMMDD): ");
        String date = input.nextLine();

        System.out.print("Enter customer name: ");
        String name = input.nextLine();

        System.out.print("Enter customer email: ");
        String email = input.nextLine();

        LeaseContract contract = new LeaseContract(date, name, email, vehicle);
        contractFileManager.saveContract(contract);
        dealership.removeVehicle(vehicle);

        System.out.printf("Lease complete! Total price: $%.2f%n", contract.getTotalPrice());
        System.out.printf("Monthly payment: $%.2f%n", contract.getMonthlyPayment());
    }

    private static Vehicle findVehicleByVin(int vin) {
        for (Vehicle v : dealership.getAllVehicles()) {
            if (v.getVin() == vin) {
                return v;
            }
        }
        return null;
    }
}


