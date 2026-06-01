package com.tss.assginment.model.employeeInterface;

public class Developer implements Employees {

    public String name;
    public double basicSalary;



    public Developer(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
        Employees.incrementCount();
    }

    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }

    @Override
    public String toString() {
        return name + " (Developer) Salary : " + calculateSalary();
    }
}