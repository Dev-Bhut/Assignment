package com.tss.assginment.model.employee;

public class Manager extends Employee {

    public Manager(String name, double basicSalary) {
        super(name, basicSalary);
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