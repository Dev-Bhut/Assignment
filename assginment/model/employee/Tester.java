package com.tss.assginment.model.employee;

public class Tester extends Employee {

    public Tester(String name, double basicSalary) {
        super(name, basicSalary);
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