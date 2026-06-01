package com.tss.assginment.model.PaymentInterface;

public class CreditCardPayment implements Payment {

    private double amount;
    private String cardNumber;
    private String cardHolder;

    public CreditCardPayment(double amount, String cardNumber, String cardHolder) {

        this.amount = amount;
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;

        Payment.incrementCount();
    }

    @Override
    public void makePayment() {

        System.out.println("\nCredit Card Payment");

        System.out.println("Amount : " + amount);

        System.out.println("Card Holder : " + cardHolder);

        System.out.println("Card Number : " + cardNumber);
    }
}