package com.tss.assginment.model.PaymentInterface;

public class UpiPayment implements Payment {

    private double amount;
    private String appName;
    private String upiId;

    public UpiPayment(double amount, String appName, String upiId) {

        this.amount = amount;
        this.appName = appName;
        this.upiId = upiId;

        Payment.incrementCount();
    }

    @Override
    public void makePayment() {

        System.out.println("\nUPI Payment");

        System.out.println("Amount : " + amount);

        System.out.println("App : " + appName);

        System.out.println("UPI ID : " + upiId);
    }
}