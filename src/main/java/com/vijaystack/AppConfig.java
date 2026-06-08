package com.vijaystack;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

	@Bean(initMethod = "init", destroyMethod = "destroy")
	public EmployeeService getEmployeeService() {
		return new EmployeeService();
	}
}