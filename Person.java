package com.codegnan.OOPsBasic;

public class Person {
	
		//instance variables(fields).
		private String name;
		private int age;
		private double height;
		
		//mutatuor methods
		public void setName(String name) {
			this.name=name;
			}
		
		public String getName() {
			return name;
		}
		
		public void setAge(int age) {
			if(age>=0) {
				this.age=age;
			}else {
				System.out.println("age cannot be negative");
			}
		}

		
		public int getAge() {
			return age;
		}
		
		public void setHeight(double height) {
			if (height>0) {
				this.height=height;
			}else {
				System.out.println("height must be +ve");
			}
		}
		
		public double getHeight() {
			return height;
		}
		
		

		public void introduce() {
			System.out.println("Hello , My Name is : "+name+" . i am "+age+" years old and "+height+" tall");
		}
		public boolean isAdult() {
			return age>=18;
		}
		public void celebrateBday() {
			age++;
			System.out.println("Happy bday "+name+" is now "+age+" old");
		}
		
		public static String getSpeciesName() {
			return "Homo spains";
			
		}
		
		public final String getIdentification() {
			return name+","+age+"years old";
		}
	}



