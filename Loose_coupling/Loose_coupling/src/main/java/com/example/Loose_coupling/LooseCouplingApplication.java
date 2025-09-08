package com.example.Loose_coupling;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LooseCouplingApplication {

	public static void main(String[] args) {
		ApplicationContext c=SpringApplication.run(LooseCouplingApplication.class, args);
		Student s=c.getBean(Student.class);
		s.writeExam();
	}

}
