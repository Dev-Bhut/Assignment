package com.tss.assginment.model.payment;

public class UPIPayment extends Payment {

    public UPIPayment(double amount){
        super(amount);
    }

    public  void makePayment(){
        System.out.println("Paid  " + amount + "  using UPI");
    };
}
