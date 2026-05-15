package com.pluralsight;

public class LeaseContract extends Contract {

    private double expectedEndingValue;
    private double leaseFee;

    public LeaseContract(String date, String customerName, String customerEmail, Vehicle vehicleSold) {
        super(date, customerName, customerEmail, vehicleSold);

        double vehiclePrice = vehicleSold.getPrice();

        this.expectedEndingValue = vehiclePrice * 0.50;
        this.leaseFee = vehiclePrice * 0.07;
    }

    public double getExpectedEndingValue() { return expectedEndingValue; }
    public void setExpectedEndingValue(double expectedEndingValue) { this.expectedEndingValue = expectedEndingValue; }

    public double getLeaseFee() { return leaseFee; }
    public void setLeaseFee(double leaseFee) { this.leaseFee = leaseFee; }

    @Override
    public double getTotalPrice() {
        return vehicleSold.getPrice() + leaseFee;
    }

    @Override
    public double getMonthlyPayment() {
        double principal = getTotalPrice() - expectedEndingValue;
        double monthlyRate = 4.0 / 100 / 12;
        int months = 36;

        double payment = principal * (monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);

        return payment;
    }
}