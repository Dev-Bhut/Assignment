package com.tss.assginment.model.employee;

public abstract class Employee
{
    public String name;
    public double basicSalary;
    public static int totalObjects = 0;
    public Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
        totalObjects++; }
    public abstract double calculateSalary();
}