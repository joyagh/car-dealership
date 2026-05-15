package com.pluralsight;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DealershipFileManager {

    private String fileName = "src/main/resources/inventory.csv";

    public Dealership getDealership() {
        Dealership dealership = null;

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {

            String firstLine = bufferedReader.readLine();
            String[] info = firstLine.split("\\|");

            String name = info[0];
            String address = info[1];
            String phoneNumber = info[2];
            dealership = new Dealership(name, address, phoneNumber);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] vehicleInfo = line.split("\\|");

                int vin = Integer.parseInt(vehicleInfo[0]);
                int year = Integer.parseInt(vehicleInfo[1]);
                String make = vehicleInfo[2];
                String model = vehicleInfo[3];
                String vehicleType = vehicleInfo[4];
                String color = vehicleInfo[5];
                int odometer = Integer.parseInt(vehicleInfo[6]);
                double price = Double.parseDouble(vehicleInfo[7]);

                Vehicle vehicle = new Vehicle(vin, year, make, model, vehicleType, color, odometer, price);
                dealership.addVehicle(vehicle);
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
            e.printStackTrace();
        }
        return dealership;
    }

    public void saveDealership(Dealership dealership) {

    }

}
