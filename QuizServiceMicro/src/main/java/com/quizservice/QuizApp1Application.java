package com.quizservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.quizservice.feign")
public class QuizApp1Application {

	public static void main(String[] args) {
		SpringApplication.run(QuizApp1Application.class, args);
	}
	
}
