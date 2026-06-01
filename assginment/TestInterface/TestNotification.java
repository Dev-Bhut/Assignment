package com.tss.assginment.TestInterface;

import com.tss.assginment.model.NotificationInterface.EmailNotification;
import com.tss.assginment.model.NotificationInterface.Notification;
import com.tss.assginment.model.NotificationInterface.PushNotification;
import com.tss.assginment.model.NotificationInterface.SmsNotification;

import javax.swing.*;
import java.util.Scanner;

public class TestNotification {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int size = 0;


        while (true) {

            System.out.print("Enter number of notifications : ");

            if (sc.hasNextInt()) {

                size = sc.nextInt();

                if (size > 0) {
                    break;
                }

                System.out.println("Size must be greater than 0");
            } else {
                System.out.println("Invalid input. Enter number only");
                sc.next();
            }
        }

        Notification[] notifications = new Notification[size];

        int count = 0;
        int choice;

        do {

            System.out.println("\n1.Email");
            System.out.println("2.SMS");
            System.out.println("3.Push");
            System.out.println("4.Send All");
            System.out.println("5.Total object");
            System.out.println("6.Exit");

            System.out.print("Enter choice : ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Enter number only");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    if (count < size) {

                        String receiver;

                        do {
                            System.out.print("Enter receiver name : ");
                            receiver = sc.nextLine();

                            if (receiver.trim().isEmpty()) {
                                System.out.println("Receiver cannot be empty");
                            }

                        } while (receiver.trim().isEmpty());

                        notifications[count++] =
                                new EmailNotification(receiver);
                    } else {
                        System.out.println("Notification array full");
                    }

                    break;

                case 2:

                    if (count < size) {

                        String receiver;

                        do {
                            System.out.print("Enter receiver name : ");
                            receiver = sc.nextLine();

                        } while (receiver.trim().isEmpty());

                        notifications[count++] =
                                new SmsNotification(receiver);
                    } else {
                        System.out.println("Notification array full");
                    }

                    break;

                case 3:

                    if (count < size) {

                        String receiver;

                        do {
                            System.out.print("Enter receiver name : ");
                            receiver = sc.nextLine();

                        } while (receiver.trim().isEmpty());

                        notifications[count++] =
                                new PushNotification(receiver);
                    } else {
                        System.out.println("Notification array full");
                    }

                    break;

                case 4:

                    System.out.println("\nSending Notifications");

                    for (int i = 0; i < count; i++) {
                        notifications[i].sendNotification();
                    }

                    break;
                case 5:
                    System.out.println(
                            "Total Notification Objects : " + Notification.getTotalObjects());
                    break;
                case 6:
                    System.out.println("Program End");
                    break;

                default:
                    System.out.println("Invalid choice. Try again");
            }

        } while (choice != 6);

        sc.close();
    }
}