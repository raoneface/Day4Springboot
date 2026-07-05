package com.example.demo;

import com.example.demo.notification.EmailService;
import com.example.demo.notification.NotificationService;
import com.example.demo.notification.PopUpService;

public class OrderService {

    NotificationService notification;
     public OrderService(NotificationService notification){
        this.notification = notification;
     }

    public void placeOrder(){
        System.out.println("Order placed");
        notification.sendNotification();
    }
}
