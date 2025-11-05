package com.codegnan.OOPsBasic;

import java.util.Scanner;

class Register {
	String name;
	int rollnum;
	int grade;
	
		public Register(String name,int rollnum,int grade) throws Exception {
		
			if(name==null || name.trim().isEmpty()) {
				//System.out.println("Error : Enter a valid name");
				//using exception
				throw new Exception("Error : Enter a valid name");
			}
			if(rollnum<=0) {
				//System.out.println("Error: rollnum must be positive");	
				throw new Exception("Error : Enter a valid rollnum");
			}
			if(grade<1 || grade>12) {
				//System.out.println("Error: grade must be between 1 and 12.");
				throw new Exception("Error : Enter a valid grade");
			}
			this.name=name;
			this.rollnum=rollnum;
			this.grade=grade;
			
		}
		public void showProfile() {
			System.out.println( "name: "+name+" , rollnum is: "+rollnum+", grade is:"+grade);
		}
}

public class Portal{
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		Register g=new Register(sc.next(),sc.nextInt(),sc.nextInt());
		g.showProfile();
	}
}
