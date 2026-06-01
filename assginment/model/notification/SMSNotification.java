package com.tss.assginment.model.notification;

public class SMSNotification extends Notification {

    public SMSNotification(String receiver) {
        super(receiver);
    }

    @Override
    public void sendNotification() {
        System.out.println("SMS notification sent to " + receiver);
    }
}