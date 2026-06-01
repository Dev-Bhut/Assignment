package com.tss.assginment.model.NotificationInterface;

public class SmsNotification implements Notification{
    public String receiver;

    public SmsNotification(String receiver) {
        this.receiver = receiver;
        Notification.incrementCount();
    }

    public void sendNotification() {
        System.out.println("SMS notification sent to " + receiver);
    }

}
