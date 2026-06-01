package com.tss.assginment.model.NotificationInterface;

public class PushNotification implements Notification{
       public String receiver;

    public PushNotification(String receiver) {
        this.receiver = receiver;
        Notification.incrementCount();
    }

    public void sendNotification() {
        System.out.println("PUSH notification sent to " + receiver);
    }
}
