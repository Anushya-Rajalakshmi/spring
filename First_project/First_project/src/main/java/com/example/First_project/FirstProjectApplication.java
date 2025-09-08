package com.example.First_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstProjectApplication {

	public static void main(String[] args) {

		ApplicationContext c = SpringApplication.run(FirstProjectApplication.class, args);
		Student s = c.getBean(Student.class);
		s.show();
	}

}
