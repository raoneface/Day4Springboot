package com.example.demo.notification;

public class PopUpService implements NotificationService{
    @Override
    public void sendNotification() {
        System.out.println("Pop Up notification");
    }
}
