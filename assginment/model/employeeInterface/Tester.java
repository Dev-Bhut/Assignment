package com.tss.assginment.model.employeeInterface;

public class Tester implements Employees{

    public String name;
    public double basicSalary;



    public Tester(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
        Employees.incrementCount();
    }

    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * 0.10);
    }

    @Override
    public String toString() {
        return name + " (Tester) Salary : " + calculateSalary();
    }
}