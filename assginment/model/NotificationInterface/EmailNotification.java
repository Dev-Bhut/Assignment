package com.tss.assginment.model.NotificationInterface;

public class EmailNotification implements  Notification{

    public String receiver;

    public EmailNotification(String receiver) {
        this.receiver = receiver;
        Notification.incrementCount();
    }

    public void sendNotification() {
        System.out.println("Email notification sent to " + receiver);
    }

}
