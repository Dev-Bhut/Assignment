package com.tss.assginment.model.notification;

public class EmailNotification extends Notification {

    public EmailNotification(String receiver) {
        super(receiver);
    }

    @Override
    public void sendNotification() {
        System.out.println("Email notification sent to " + receiver);
    }
}