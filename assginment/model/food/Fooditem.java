package com.tss.assginment.model.food;

public abstract class Fooditem {

   public String itemName;
    public  double price;

 public static int totalObjects = 0;



   public  Fooditem(String itemName, double price) {
          this.itemName = itemName;
          this.price = price;
          totalObjects++;
     }

     public abstract  double displayBill();



}