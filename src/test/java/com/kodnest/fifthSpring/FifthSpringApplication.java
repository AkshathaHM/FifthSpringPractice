package com.kodnest.fifthSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FifthSpringApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(FifthSpringApplication.class, args);

		Employee emp = context.getBean(Employee.class);
		System.out.println(emp);
	}
}
