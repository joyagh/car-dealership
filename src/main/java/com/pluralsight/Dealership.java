package com.pluralsight;

import java.util.ArrayList;

public class Dealership {
    private String name, address, phone;

    private ArrayList<Vehicle> inventory = new ArrayList<>();

    public Dealership(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public ArrayList<Vehicle> getAllVehicles() {
        return inventory;
    }

    public void addVehicle(Vehicle vehicle) {
        inventory.add(vehicle);
    }

    public ArrayList<Vehicle> getVehicleByPrice(double min, double max) {
        return null;

    }

    public ArrayList<Vehicle> getVehicleByMakeModel(String make, String model) {
        return null;

    }

    public ArrayList<Vehicle> getVehicleByYear(int min, int max) {
        return null;

    }

    public ArrayList<Vehicle> getVehicleByColor(String color) {
        return null;

    }

    public ArrayList<Vehicle> getVehicleByMileage(int min, int max) {
        return null;

    }

    public ArrayList<Vehicle> getVehicleByType(String vehicleType) {
        return null;

    }

    public void removeVehicle(Vehicle vehicle) {
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).getVin() == vehicle.getVin()) {
                inventory.remove(i);
                break;

            }
        }
    }
}