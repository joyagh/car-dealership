package com.pluralsight;

import java.util.ArrayList;

public class Dealership {
    private String name, address, phone;

    private ArrayList<Vehicle> inventory;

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
    public ArrayList<Vehicle> getAllVehicles(){
        return inventory;
    }
    public void addVehicle(Vehicle vehicle){
        inventory.add(vehicle);
    }
    public ArrayList<Vehicle> getVehicleByPrice(){
        return null;

    }
    public ArrayList<Vehicle> getVehicleByMakeModel(){
        return null;

    }
    public ArrayList<Vehicle> getVehicleByYear(){
        return null;

    }
    public ArrayList<Vehicle> getVehicleByColor(){
        return null;

    }
    public ArrayList<Vehicle> getVehicleByMileage(){
        return null;

    }
    public ArrayList<Vehicle> getVehicleByType(){
        return null;

    }
}
