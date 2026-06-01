package com.tss.assginment.model.payment;

public  abstract class Payment {

    public double amount;
    public static int totalobject;

    public Payment(double amount) {
        this.amount = amount;
        totalobject++;
    }

    public abstract void makePayment();
}

