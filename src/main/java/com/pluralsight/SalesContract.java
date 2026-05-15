package com.pluralsight;

public class SalesContract extends Contract {

    private double salesTaxAmount;
    private double recordingFee;
    private double processingFee;
    private boolean financeOption;

    public SalesContract(String date, String customerName, String customerEmail,
                         Vehicle vehicleSold, boolean financeOption) {
        super(date, customerName, customerEmail, vehicleSold);

        double vehiclePrice = vehicleSold.getPrice();

        this.salesTaxAmount = vehiclePrice * 0.05;
        this.recordingFee = 100.00;
        this.processingFee = (vehiclePrice < 10000) ? 295.00 : 495.00;
        this.financeOption = financeOption;
    }

    public double getSalesTaxAmount() { return salesTaxAmount; }
    public void setSalesTaxAmount(double salesTaxAmount) { this.salesTaxAmount = salesTaxAmount; }

    public double getRecordingFee() { return recordingFee; }
    public void setRecordingFee(double recordingFee) { this.recordingFee = recordingFee; }

    public double getProcessingFee() { return processingFee; }
    public void setProcessingFee(double processingFee) { this.processingFee = processingFee; }

    public boolean isFinanceOption() { return financeOption; }
    public void setFinanceOption(boolean financeOption) { this.financeOption = financeOption; }

    @Override
    public double getTotalPrice() {
        return vehicleSold.getPrice() + salesTaxAmount + recordingFee + processingFee;
    }

    @Override
    public double getMonthlyPayment() {
        if (!financeOption) {
            return 0.0;
        }

        double totalPrice = getTotalPrice();
        double monthlyRate;
        int months;

        if (totalPrice >= 10000) {
            monthlyRate = 4.25 / 100 / 12;
            months = 48;
        } else {
            monthlyRate = 5.25 / 100 / 12;
            months = 24;
        }

        double payment = totalPrice * (monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);

        return payment;
    }
}
