package com.tss.assginment.model.employeeInterface;

public interface Employees {

    int[] totalObjects = {0};

    double calculateSalary();

    static void incrementCount() {
        totalObjects[0]++;
    }

    static int getTotalObjects() {
        return totalObjects[0];
    }


}