package com.tss.assginment.model.food;

public class Burger extends Fooditem {

    public Burger(String itemName, double price) {
        super(itemName, price);
    }

    public double displayBill() {

        double finalBill = price + (price * 0.02);

     return  finalBill;
    }
    public String toString() {
        return itemName + " Burger Bill : " + displayBill();
    }
}
