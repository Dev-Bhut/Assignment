package com.tss.assginment.model.food;

public class Dessert extends Fooditem {


    public Dessert(String itemName, double price) {
        super(itemName, price);
    }

    public double displayBill() {

        double finalBill = price + (price * 0.08);

        return finalBill;
    }

    @Override
    public String toString() {
        return itemName + " Dessert Bill : " + displayBill();
    }
}
