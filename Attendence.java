package com.codegnan.OOPsBasic;

import java.util.Scanner;

class AttendenceSystem {
	int id;
	String name;
	String status;
	
	public AttendenceSystem(int id,String name,String status) throws Exception {
		if(id<=0) {
			throw new Exception("Error : enter positive id");
		}
		if(name==null || name.trim().isEmpty()) {
			throw new Exception("Error : name should not be empty");
		}
		if(!(status.equals("Present") || status.equals("Absent"))) {
			throw new Exception("Error : enter valid status");
		}
		this.id=id;
		this.name=name;
		this.status=status;
		
	}
	
	public void display() {
		System.out.println("ID ["+id+"] , Name ["+name+"], Status ["+status+"]");
	}
}

public class Attendence{
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		
		AttendenceSystem a1=new AttendenceSystem(sc.nextInt(),sc.next(),sc.next());
		a1.display();
		
	}
}












