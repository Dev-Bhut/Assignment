package com.tss.assginment.model.notification;

public abstract class Notification {

    public String receiver;

    public static int totalObjects = 0;

    public Notification(String receiver) {
        this.receiver = receiver;
        totalObjects++;
    }

    public abstract void sendNotification();
}