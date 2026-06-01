package com.tss.assginment.model.payment;

public class CreditCardPayment extends Payment {
    public CreditCardPayment(double amount) {
        super(amount);
    }


    @Override
    public void makePayment() {
        System.out.println("paid" + "   " + amount + "  using CreditCard");
    }

}
