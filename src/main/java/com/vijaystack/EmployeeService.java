package com.vijaystack;

public class EmployeeService {
	
	// Constructor
	public EmployeeService() {
		System.out.println("1. Bean Object Created..");
	}
	
	public void init() {
		System.out.println("2. Intialized the Bean :: Method Called...");
	}

	
	public void getEmployee() {
		System.out.println("3. Bean is Ready To Use..");
	}
	
	public void destroy() {
		System.out.println("4. Bean is Destroyed..");
	}

	
}
