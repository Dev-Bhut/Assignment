package com.tss.assginment.test;

import com.tss.assginment.model.employee.Developer;
import com.tss.assginment.model.employee.Employee;
import com.tss.assginment.model.employee.Manager;
import com.tss.assginment.model.employee.Tester;

import java.util.Scanner;

public class TestEmployeeManagement {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int size;


        while (true) {
            System.out.print("Enter number of employees : ");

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

        Employee[] employees = new Employee[size];
        int count = 0;

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Developer");
            System.out.println("2. Add Tester");
            System.out.println("3. Add Manager");
            System.out.println("4. Display Salaries");
            System.out.println("5. Total Objects");
            System.out.println("6. Exit");

            int choice;

            while (true) {
                System.out.print("Enter choice : ");
                choice = scanner.nextInt();
                scanner.nextLine();


                switch (choice) {

                    case 1:
                    case 2:
                    case 3:

                        if (count >= size) {
                            System.out.println("Array Full");
                            break;
                        }

                        String name;

                        while (true) {
                            System.out.print("Enter Name : ");
                            name = scanner.nextLine();

                            if (!name.trim().isEmpty()) {
                                break;
                            }

                            System.out.println("employee name can not be empty");
                        }

                        double salary;

                        while (true) {
                            System.out.print("Enter Basic Salary : ");

                            if (scanner.hasNextDouble()) {

                                salary = scanner.nextDouble();
                                scanner.nextLine();

                                if (salary > 0) {
                                    break;
                                }

                                System.out.println(
                                        "Salary must be greater than 0");
                            } else {
                                System.out.println(
                                        "Invalid salary input");
                                scanner.next();
                            }
                        }

                        if (choice == 1)
                            employees[count++] =
                                    new Developer(name, salary);

                        else if (choice == 2)
                            employees[count++] =
                                    new Tester(name, salary);

                        else
                            employees[count++] =
                                    new Manager(name, salary);

                        System.out.println("Employee Added");

                        break;

                    case 4:

                        if (count == 0) {
                            System.out.println("No Employees Found");
                        } else {
                            System.out.println("\nEmployee Salaries");

                            for (int i = 0; i < count; i++) {
                                System.out.println(employees[i]);
                            }
                        }

                        break;

                    case 5:

                        System.out.println(
                                "Total Objects Created : "
                                        + Employee.totalObjects);

                        break;

                    case 6:

                        System.out.println("Application Closed");
                        scanner.close();
                        return;
                }
            }
        }
    }
}