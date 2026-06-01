package com.tss.assginment.model.foodInterface;

public interface Food {

    int[] totalObjects = {0};

    double displayBill();

    static void incrementCount() {
        totalObjects[0]++;
    }

    static int getTotalObjects() {
        return totalObjects[0];
    }
}