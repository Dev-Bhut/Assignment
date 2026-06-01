package com.tss.assginment.model.notification;

public class PushNotification extends Notification {

    public PushNotification(String receiver) {
        super(receiver);
    }

    @Override
    public void sendNotification() {
        System.out.println("Push notification sent to " + receiver);
    }
}