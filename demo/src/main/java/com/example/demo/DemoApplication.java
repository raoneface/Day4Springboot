package com.example.demo;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		OrderService order = new OrderService();
		order.placedOrder();
		EmailService email1 = new EmailService();
		email1.sendEmailService();
	}

}
