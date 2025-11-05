package com.codegnan.OOPsBasic;

public class Main {

	

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Person p=new Person();
			p.setName("sulli");
			p.setAge(15);
			p.setHeight(21.56);
			p.getHeight();
			p.getAge();
			p.getName();
			// operational methods
			p.introduce();
			p.celebrateBday();
			System.out.println(p.isAdult());    
			p.introduce();
			
			System.out.println(Person.getSpeciesName());
			System.out.println(p.getIdentification());
	}

}
