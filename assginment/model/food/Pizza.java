package com.tss.assginment.model.food;

public class Pizza extends Fooditem {



    public Pizza(String itemName, double price) {
        super(itemName, price);
    }

    public double displayBill() {

        double finalBill = price + (price * 0.05);

       return finalBill;
    }
    public String toString() {
        return itemName + " Pizza Bill : " + displayBill();
    }

}









