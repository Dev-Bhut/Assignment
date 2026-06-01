package com.tss.assginment.test;

import com.tss.assginment.model.payment.CreditCardPayment;
import com.tss.assginment.model.payment.NetBankingPayment;
import com.tss.assginment.model.payment.Payment;
import com.tss.assginment.model.payment.UPIPayment;

import java.util.Scanner;

public class PaymentTest {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int size;

        while (true) {
            System.out.print("Enter number of payments : ");

            if (scanner.hasNextInt()) {
                size = scanner.nextInt();

                if (size > 0)
                    break;

                System.out.println("Size must be greater than 0");
            } else {
                System.out.println("Invalid input");
                scanner.next();
            }
        }

        Payment[] payments = new Payment[size];


        int count = 0;
        int menuChoice;

        do {
            System.out.println("\n===== PAYMENT MENU =====");
            System.out.println("1. Add Payment");
            System.out.println("2. Show Payment Details");
            System.out.println("3. Show Total Objects");
            System.out.println("4. Exit");

            System.out.print("Enter choice : ");
            menuChoice = scanner.nextInt();

            switch (menuChoice) {

                case 1:

                    if (count == size) {
                        System.out.println("Payment storage full");
                        break;
                    }

                    System.out.println("\n1. Credit Card");
                    System.out.println("2. UPI");
                    System.out.println("3. Net Banking");

                    System.out.print("Enter payment type : ");
                    int choice = scanner.nextInt();

                    double amount;

                    while (true) {
                        System.out.print("Enter amount : ");
                        amount = scanner.nextDouble();

                        if (amount > 0)
                            break;

                        System.out.println(
                                "Amount must be greater than 0");
                    }

                    if (choice == 1)
                        payments[count++] =
                                new CreditCardPayment(amount);

                    else if (choice == 2)
                        payments[count++] =
                                new UPIPayment(amount);

                    else if (choice == 3)
                        payments[count++] =
                                new NetBankingPayment(amount);

                    else
                        System.out.println("Invalid payment type");

                    break;

                case 2:

                    System.out.println("\nPayment Details");

                    if (count == 0) {
                        System.out.println("No payments found");
                    } else {

                        for (int i = 0; i < count; i++) {
                            payments[i].makePayment();
                        }
                    }

                    break;

                case 3:

                    System.out.println(
                            "Total Objects Created : "
                                    + Payment.totalobject);

                    break;

                case 4:

                    System.out.println("Exiting...");
                    break;

                default:

                    System.out.println("Invalid menu choice");
            }

        } while (menuChoice != 4);

        scanner.close();
    }
}