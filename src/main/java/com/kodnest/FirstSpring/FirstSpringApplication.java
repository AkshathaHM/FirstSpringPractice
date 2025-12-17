package com.kodnest.FirstSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstSpringApplication {

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(FirstSpringApplication.class, args);
		Student student = ac.getBean(Student.class);
		System.out.println(student.id + " " + student.name);
	}

}
