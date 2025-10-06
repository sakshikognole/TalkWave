package com.chat.chatapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChatappApplication {

	public static void main(String[] args) {

		SpringApplication.run(ChatappApplication.class, args);
		System.out.println("✅ Application is running at: http://localhost:8080/chat");
	}

}
