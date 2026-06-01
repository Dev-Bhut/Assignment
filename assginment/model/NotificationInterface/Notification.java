package com.tss.assginment.model.NotificationInterface;

public interface Notification {

    int[] totalObjects = {0};

     void sendNotification();

    static void incrementCount() {
        totalObjects[0]++;
    }

    static int getTotalObjects() {
        return totalObjects[0];
    }

}
