package com.pluralsight;
import java.io.BufferedReader;
import java.io.FileReader;

public class DealershipFileManager {

    private String fileName = "src/main/resources/inventory.csv";

    public Dealership getDealership() {
        Dealership dealership = null;

        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName));

            String line = bufferedReader.readLine();
            String[] info = line.split("\\|");

            String name = info[0];
            String address = info[1];
            String phoneNumber = info[2];
            dealership = new Dealership(name, address,phoneNumber);
        }

    }
}
