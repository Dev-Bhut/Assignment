package com.tss.assginment.TestInterface;

import java.util.Scanner;

import com.tss.assginment.model.PaymentInterface.*;

public class TestPayment {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int size;
        while (true) {
            System.out.print("Enter payment size : ");
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                if (size > 0)
                    break;
                System.out.println("Size > 0 required");
            } else {
                System.out.println("Invalid input");
                scanner.next();
            }
        }
        Payment[] payments = new Payment[size];

        int count = 0;
        int menuChoice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 Add Payment");
            System.out.println("2 Show Payments");
            System.out.println("3 Total Objects");
            System.out.println("4 Exit");

            menuChoice = scanner.nextInt();

            switch (menuChoice) {
                case 1:
                    if (count == size) {
                        System.out.println("Payment array is Full");
                        break;
                    }
                    System.out.println("\n1 Credit Card");
                    System.out.println("2 UPI");
                    System.out.println("3 Net Banking");

                    int choice = scanner.nextInt();

                    double amount;

                    while (true) {
                        System.out.print("Amount : ");
                        amount = scanner.nextDouble();
                        if (amount > 0)
                            break;
                        System.out.println("Invalid amount");
                    }

                    scanner.nextLine();

                    if (choice == 1) {
                        System.out.print("Card Holder : ");
                        String holder = scanner.nextLine();
                        System.out.print("Card Number : ");
                        String cardNo = scanner.nextLine();
                        payments[count++] = new CreditCardPayment(amount, cardNo, holder);
                    }

                    else if (choice == 2) {
                        System.out.println("\nSelect App");
                        System.out.println("1 Paytm");
                        System.out.println("2 GooglePay");
                        System.out.println("3 PhonePe");

                        int app = scanner.nextInt();
                        scanner.nextLine();

                        String appName = "";

                        switch (app) {
                            case 1:
                                appName = "Paytm";
                                break;

                            case 2:
                                appName = "GooglePay";
                                break;

                            case 3:
                                appName = "PhonePe";
                                break;
                        }

                        System.out.print("UPI ID : ");

                        String upi = scanner.nextLine();

                        payments[count++] = new UpiPayment(amount, appName, upi);
                    }

                    else if (choice == 3) {

                        System.out.print("Bank Name : ");
                        String bank = scanner.nextLine();
                        System.out.print("Account Number : ");
                        String account = scanner.nextLine();
                        payments[count++] = new NetBankingPayment(amount, bank, account);
                    }

                    else {
                        System.out.println("Invalid Type");
                    }

                    break;

                case 2:

                    if (count == 0) {
                        System.out.println("No Payments");
                    }

                    else {
                        for (int i = 0; i < count; i++) {
                            payments[i].makePayment();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Objects : " + Payment.getTotalObject());
                    break;

                case 4:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (menuChoice != 4);

        scanner.close();
    }
}