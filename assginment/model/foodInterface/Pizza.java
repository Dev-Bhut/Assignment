package com.tss.assginment.model.foodInterface;

public class Pizza implements Food{
    public String itemName;
    public  double price;


    public Pizza(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
        Food.incrementCount();
    }

    @Override
    public double displayBill() {
        double finalBill = price + (price * 0.05);
        return finalBill;
    }
    public String toString() {
        return itemName + " Pizza Bill : " + displayBill();
    }
}
