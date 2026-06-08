package com.vijaystack;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	
	public static void main(String[] args) {

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		EmployeeService bean = context.getBean(EmployeeService.class);
		// bean we are using
		bean.getEmployee();
		// bean destroyed
		context.close();
	}
}
