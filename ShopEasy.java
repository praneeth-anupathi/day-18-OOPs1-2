package com.codegnan.OOPsBasic;

import java.util.Scanner;

class Product {
	 String name;
	 double price;
	 int quantity;
	 
	 public Product(String name,double price,int quantity)throws Exception {
		 if(name==null||name.trim().isEmpty()) {
			 throw new Exception("name should not be empty");
		 }
		 if(price<1) {
			 throw new Exception("price should be positive");
		 }
		 if(quantity<1) {
			 throw new Exception("quantity should be positive");
		 }
		 this.name=name;
		 this.price=price;
		 this.quantity=quantity;
	 }
	 
	 void display() {
		 System.out.println("name: ["+name+"], Price: ["+price+"], quantity: ["+quantity+"]");
	 }
}
 
 public class ShopEasy{
	 public static void main(String[] args) throws Exception {
		 Scanner sc = new Scanner(System.in);
		 Product p1=new Product(sc.next(),sc.nextDouble(),sc.nextInt());
		 p1.display();
	 }
 }
 
 
 
