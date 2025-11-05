package com.codegnan.OOPsBasic;

import java.util.Scanner;

public class Student {
	int rollnum;
	String name;
	public Student(int rollnum, String name) {
		super();
		this.rollnum = rollnum;
		this.name = name;
	}
	
	public void  display() {
		System.out.println("roll number : "+ rollnum);
		System.out.println("Name : "+name);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int rollnum=sc.nextInt();
		String name=sc.next();
		Student s1=new Student(rollnum,name);
		s1.display();
		sc.close();
	}
}
