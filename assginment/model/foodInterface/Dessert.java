package com.tss.assginment.model.foodInterface;

public class Dessert implements Food{
    public String itemName;
    public double price;

    public Dessert(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
        Food.incrementCount();
    }


    @Override
    public double displayBill() {
        double finalBill = price + (price * 0.08);
        return finalBill;

    }
    public String toString() {
        return itemName + " Dessert Bill : " + displayBill();
    }
}
