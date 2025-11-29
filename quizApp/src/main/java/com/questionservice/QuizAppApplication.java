package com.questionservice;

import org.springframework.boot.SpringApplication;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootApplication
public class QuizAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(QuizAppApplication.class, args);
	}
	
	@Autowired
	Environment env;

	@PostConstruct
	public void test() {
	    System.out.println("APP NAME = " + env.getProperty("spring.application.name"));
	}


}
