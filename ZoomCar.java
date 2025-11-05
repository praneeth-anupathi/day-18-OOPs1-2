package com.codegnan.OOPsBasic;

import java.util.Scanner;

class Car {
		String brand;
		String model;
		int price;
	


	public Car(String brand,String model,int price) {
	 
	
		if(brand==null || brand.trim().isEmpty()) {
		System.out.println("Error : it can not be empty");
	}
	
		if(model==null || model.trim().isEmpty()) {
			System.out.println("Error : it can not be null");
		}
		
		if(price<=0) {
			System.out.println("Error : enter valid amount");
		}
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	
	public void display() {
		System.out.println("Brand is : "+brand+", Model is : "+model+", price is : "+price);
	}
}
	 public class ZoomCar{
		 public static void main(String[] args) {
			 Scanner sc= new Scanner(System.in);
			 Car car1=new Car(sc.next(),sc.next(),sc.nextInt());
			 car1.display();
		 }
	 }

	
	