package com.codegnan.OOPsBasic;

public class Students {
	
	//instance variables
	String name;
	int rollnum;
	int[] marks=new int[3];
	
	//default constructor
	public Students() {
		name="unknown";
		rollnum=0;
		marks[0]=0;
		marks[1]=0;
		marks[2]=0;
	}
	
	//parameterized constructor
	public Students(String name,int rollnum , int[] marks) {
		this.name=name;
		this.rollnum=rollnum;
		this.marks=marks;
	}
	
	//display method
	 void displayDetails() {
		System.out.println("name is : "+name);
		System.out.println("roll num : "+rollnum);
		System.out.println("marks : ");
			for(int m : marks) {
				System.out.println(m+" ");
			}
	}
	
	//method to calculate sum
	 int calculateTotal() {
		int total=0;
		for(int m:marks) {
			total+=m;
		}
		return total;
	}
	
	//method to get average
	 double calculateAvg() {
		return calculateTotal()/3;
	}
	

}
