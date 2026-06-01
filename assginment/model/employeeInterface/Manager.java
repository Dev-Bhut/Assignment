package com.tss.assginment.model.employeeInterface;

public class Manager implements Employees {

    public String name;
    public double basicSalary;



    public Manager(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
        Employees.incrementCount();
    }

    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * 0.35);
    }

    @Override
    public String toString() {
        return name + " (Manager) Salary : " + calculateSalary();
    }
}