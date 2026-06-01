package com.tss.assginment.model.employee;

public class Developer extends Employee {

    public Developer(String name, double basicSalary) {
        super(name, basicSalary);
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