package com.pluralsight;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ContractFileManager {

    private String fileName = "contracts.csv";

    public void saveContract(Contract contract) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, true))) {

            Vehicle v = contract.getVehicleSold();

            String sharedPart = contract.getDate() + "|" +
                    contract.getCustomerName() + "|" +
                    contract.getCustomerEmail() + "|" +
                    v.getVin() + "|" +
                    v.getYear() + "|" +
                    v.getMake() + "|" +
                    v.getModel() + "|" +
                    v.getVehicleType() + "|" +
                    v.getColor() + "|" +
                    v.getOdometer() + "|" +
                    v.getPrice();

            if (contract instanceof SalesContract) {
                SalesContract sc = (SalesContract) contract;

                String specificPart = sc.getSalesTaxAmount() + "|" +
                        sc.getRecordingFee() + "|" +
                        sc.getProcessingFee() + "|" +
                        sc.getTotalPrice() + "|" +
                        (sc.isFinanceOption() ? "YES" : "NO") + "|" +
                        sc.getMonthlyPayment();

                writer.println("SALE|" + sharedPart + "|" + specificPart);

            } else {
                LeaseContract lc = (LeaseContract) contract;

                String specificPart = lc.getExpectedEndingValue() + "|" +
                        lc.getLeaseFee() + "|" +
                        lc.getTotalPrice() + "|" +
                        lc.getMonthlyPayment();

                writer.println("LEASE|" + sharedPart + "|" + specificPart);
            }

        } catch (IOException e) {
            System.out.println("Error saving contract to file.");
            e.printStackTrace();
        }
    }
}