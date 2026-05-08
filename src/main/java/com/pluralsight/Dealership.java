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
}
