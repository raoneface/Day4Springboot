package com.example.demo;
import com.example.demo.notification.EmailService;
import com.example.demo.notification.NotificationService;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		NotificationService notification = new EmailService();
		OrderService order = new OrderService(notification);
		order.placeOrder();
	}
}
