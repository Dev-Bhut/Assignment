package com.tss.assginment.model.foodInterface;

public class Burger implements  Food{

    public String itemName;
    public  double price;

    public Burger(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
        Food.incrementCount();
    }

    public double displayBill() {

        double finalBill = price + (price * 0.02);

        return  finalBill;
    }
    public String toString() {
        return itemName + " Burger Bill : " + displayBill();
    }
}
