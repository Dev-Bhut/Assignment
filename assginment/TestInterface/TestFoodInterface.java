package com.tss.assginment.TestInterface;

import com.tss.assginment.model.foodInterface.Burger;
import com.tss.assginment.model.foodInterface.Dessert;
import com.tss.assginment.model.foodInterface.Food;
import com.tss.assginment.model.foodInterface.Pizza;

import java.util.Scanner;

public class TestFoodInterface {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int size;

        while (true) {
            System.out.print("Enter number of food items : ");

            if (scanner.hasNextInt()) {
                size = scanner.nextInt();

                if (size > 0) {
                    scanner.nextLine();
                    break;
                }

                System.out.println("Size must be greater than 0");

            } else {
                System.out.println("Invalid input");
                scanner.next();
            }
        }

        // Interface reference array
        Food[] foods = new Food[size];

        int count = 0;
        int choice;

        do {

            System.out.println("\n===== FOOD MENU =====");
            System.out.println("1. Add Pizza");
            System.out.println("2. Add Burger");
            System.out.println("3. Add Dessert");
            System.out.println("4. Show Bills");
            System.out.println("5. Show Total Objects");
            System.out.println("6. Exit");


            System.out.print("Enter choice : ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    if (count < size) {

                        System.out.print("Pizza Name : ");
                        String pizzaName = scanner.nextLine();

                        System.out.print("Price : ");
                        double pizzaPrice = scanner.nextDouble();

                        foods[count++] =
                                new Pizza(pizzaName, pizzaPrice);

                        System.out.println("Pizza Added");

                    } else {
                        System.out.println("Array Full");
                    }

                    break;

                case 2:

                    if (count < size) {

                        System.out.print("Burger Name : ");
                        String burgerName = scanner.nextLine();

                        System.out.print("Price : ");
                        double burgerPrice = scanner.nextDouble();

                        foods[count++] =
                                new Burger(burgerName, burgerPrice);

                        System.out.println("Burger Added");

                    } else {
                        System.out.println("Array Full");
                    }

                    break;

                case 3:

                    if (count < size) {

                        System.out.print("Dessert Name : ");
                        String dessertName = scanner.nextLine();

                        System.out.print("Price : ");
                        double dessertPrice = scanner.nextDouble();

                        foods[count++] =
                                new Dessert(dessertName, dessertPrice);

                        System.out.println("Dessert Added");

                    } else {
                        System.out.println("Array Full");
                    }

                    break;

                case 4:

                    System.out.println("\n===== BILLS =====");

                    if (count == 0) {
                        System.out.println("No items found");
                    }

                    for (int i = 0; i < count; i++) {
                        System.out.println(foods[i]);
                    }

                    break;
                case 5:
                    System.out.println(
                            "Total Objects Created : "
                                    + Food.getTotalObjects()
                    );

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