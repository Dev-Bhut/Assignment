package com.tss.assginment.model.payment;

public class NetBankingPayment extends Payment {
    public NetBankingPayment(double amount) {
        super(amount);
    }

    public void  makePayment(){
       System.out.println("paid" + "  " + amount + "  using NetBanking");
    };
}
