package com.codegnan.OOPsBasic;

import java.util.Scanner;

class GymMember {
	 String name;
	 int steps;
	 int calories;
	 
	 public GymMember(String name,int steps,int calories)throws Exception{
		 if(name==null||name.trim().isEmpty()) {
			 throw new Exception("enter valid name");
		 }
		 if(steps<=0) {
			 throw new Exception("steps must be positive");
		 }
		 if(calories<=0) {
			 throw new Exception("calories must be positive");
		 }
		 this.name=name;
		 this.steps=steps;
		 this.calories=calories;
	 }
	 
	 public void display() {
		 System.out.println("name: ["+name+"], steps: ["+steps+"], Calories: ["+calories+"]");
	 }
}
 
 public class FitLife{
	 public static void main(String[] args) throws Exception {
		 Scanner sc = new Scanner(System.in);
		 GymMember x=new GymMember(sc.next(),sc.nextInt(),sc.nextInt());
		 x.display();
	 }
 }
 
 
