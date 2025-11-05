package com.codegnan.OOPsBasic;

public class StudentDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students student1= new Students();
		
		int[] marks= {85,92,79};
		Students student2=new Students("praneeth",101,marks);
		
		System.out.println("-----Student1 Details------");
		student1.displayDetails();
		System.out.println("Total marks : "+student1.calculateTotal());
		System.out.println("Average marks : "+student1.calculateAvg());
		
		System.out.println("Student2 Details");
		student2.displayDetails();
		System.out.println("total marks : "+student2.calculateTotal());
		System.out.println("Average marks : "+student2.calculateAvg());
	}

}
