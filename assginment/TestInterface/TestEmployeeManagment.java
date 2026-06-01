package com.tss.assginment.TestInterface;


import com.tss.assginment.model.employeeInterface.Manager;
import com.tss.assginment.model.employeeInterface.Tester;
import com.tss.assginment.model.employeeInterface.Developer;
import com.tss.assginment.model.employeeInterface.Employees;


import java.util.Arrays;
import java.util.Scanner;

public  class TestEmployeeManagment {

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
                }

                System.out.println(
                        "Size must be greater than 0");

            } else {

                System.out.println(
                        "Invalid input. Enter numbers only.");

                scanner.next();
            }
        }

        Employees[] employee = new Employees[size];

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

                            if (!name.trim().isEmpty())
                                break;

                            System.out.println("Employee name cannot be empty");
                        }

                        double salary;

                        while (true) {

                            System.out.print("Enter Basic Salary : ");

                            if (scanner.hasNextDouble()) {

                                salary = scanner.nextDouble();
                                scanner.nextLine();

                                if (salary > 0)
                                    break;

                                System.out.println("Salary must be greater than 0");

                            } else {

                                System.out.println("Invalid salary input");

                                scanner.next();
                            }
                        }

                        if (choice == 1){
                            employee[count++] = new Developer(name,salary);
                        }else if (choice == 2)
                            employee[count++] = new Tester(name, salary);
                        else
                            employee[count++] = new Manager(name, salary);

                        System.out.println(
                                "Employee Added");

                        break;

                    case 4:

                        if (count == 0) {

                            System.out.println("No Employees Found");

                        } else {

                            System.out.println("\nEmployee Salaries");

                            for (int i = 0; i < count; i++) {
                                System.out.println(employee[i]);
                            }
                        }

                        break;

                    case 5:
                        System.out.println("Total Objects Created : " + Arrays.toString(Employees.totalObjects));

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