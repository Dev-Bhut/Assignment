package com.tss.assginment.model.PaymentInterface;

public class NetBankingPayment implements Payment {

    private double amount;
    private String bankName;
    private String accountNumber;

    public NetBankingPayment(double amount, String bankName, String accountNumber) {

        this.amount = amount;
        this.bankName = bankName;
        this.accountNumber = accountNumber;

        Payment.incrementCount();
    }

    @Override
    public void makePayment() {

        System.out.println("\nNet Banking Payment");

        System.out.println("Amount : " + amount);

        System.out.println("Bank : " + bankName);

        System.out.println("Account No : " + accountNumber);
    }
}