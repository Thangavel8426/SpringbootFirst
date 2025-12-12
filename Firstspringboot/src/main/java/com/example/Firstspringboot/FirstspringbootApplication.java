package com.example.Firstspringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstspringbootApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(FirstspringbootApplication.class, args);
		Student s1= context.getBean(Student.class);



		s1.exam();

	}

}
