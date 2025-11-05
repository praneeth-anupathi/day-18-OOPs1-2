package com.codegnan.OOPsBasic;

public class Employee {
	int id;
	String name;
	String department;
	
	//default constructor
	public Employee() {
		this(0,"unknown");
		System.out.println("default constructor called");
	}
	
	public Employee(int id,String name) {
		this(id,name,"undefined");
		System.out.println("2 parameter constructor called");
	}
	public Employee(int id,String name,String department) {
		this.name=name;
		this.id=id;
		this.department=department;
		System.out.println("3 parameter constructor called");
	}
	public void display() {
		System.out.println("id: "+id);
		System.out.println("name :"+name);
		System.out.println("department : "+department);
	}
	
	public static void main(String[] args) {
		Employee e1=new Employee(10,"man");
		e1.display();
	}


}
