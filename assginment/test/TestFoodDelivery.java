package com.tss.assginment.test;

import com.tss.assginment.model.food.Burger;
import com.tss.assginment.model.food.Dessert;
import com.tss.assginment.model.food.Fooditem;
import com.tss.assginment.model.food.Pizza;

import java.util.Scanner;

public class TestFoodDelivery {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

      int size;

        while (true) {
            System.out.print("Enter number of food item : ");

            if (scanner.hasNextInt()) {
                size = scanner.nextInt();

                if (size > 0) {
                    scanner.nextLine();
                    break;
                } else {
                    System.out.println("Size must be greater than 0");
                }
            } else {
                System.out.println("Invalid input. Enter numbers only.");
                scanner.next();
            }
        }

        Fooditem[] foods = new Fooditem[size];
        int count = 0;

        int choice;

        do {
            System.out.println("\n===== FOOD DELIVERY MENU =====");
            System.out.println("1. Add Pizza");
            System.out.println("2. Add Burger");
            System.out.println("3. Add Dessert");
            System.out.println("4. Show Bills");
            System.out.println("5. Show Total Objects");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                      if(count < size) {
                          System.out.print("Enter Pizza Name : ");
                          String pizzaName = scanner.nextLine();

                          System.out.print("Enter Price : ");
                          double pizzaPrice = scanner.nextDouble();

                          foods[count++] =
                                  new Pizza(pizzaName, pizzaPrice);

                          System.out.println("Pizza Added");
                      }else{
                          System.out.println("Array is full");
                      }
                      break;

                case 2:
                    if(count < size) {

                        System.out.print("Enter Burger Name : ");
                        String burgerName = scanner.nextLine();

                        System.out.print("Enter Price : ");
                        double burgerPrice = scanner.nextDouble();

                        foods[count++] =
                                new Burger(burgerName, burgerPrice);

                        System.out.println("Burger Added");
                    }else{
                        System.out.println("Array is full");
                    }
                    break;

                case 3:
                      if(count < size)
                          {
                              System.out.print("Enter Dessert Name : ");
                              String dessertName = scanner.nextLine();

                              System.out.print("Enter Price : ");
                              double dessertPrice = scanner.nextDouble();

                              foods[count++] =
                                      new Dessert(dessertName, dessertPrice);

                              System.out.println("Dessert Added");
                          }else{
                              System.out.println("array is full");
                          }
                          break;

                case 4:

                    System.out.println("\n===== GENERATED BILLS =====");

                    if (count == 0) {
                        System.out.println("No items found");
                    }

                    for (int i = 0; i < count; i++) {
                        System.out.println(foods[i]);
                        System.out.println("----------------");
                    }

                    break;

                case 5:

                    System.out.println(
                            "Total Objects : "
                                    + Fooditem.totalObjects);

                    break;

                case 6:

                    System.out.println("Application Closed");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        scanner.close();
    }
}