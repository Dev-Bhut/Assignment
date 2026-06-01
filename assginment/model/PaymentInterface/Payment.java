package com.tss.assginment.model.PaymentInterface;

public interface Payment {

    int[] totalObject = {0};
     void makePayment();

    static void incrementCount(){
        totalObject[0]++;
    }

    static int getTotalObject(){
        return totalObject[0];
    }

}
