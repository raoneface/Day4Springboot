package com.example.demo;

public class OrderService {
    EmailService mail1 = new EmailService();
    public void placedOrder(){
        System.out.println("order placed");
        mail1.sendEmailService();
    }
}
