package com.codegnan.OOPsBasic;

import java.util.Scanner;

class Management {
	String item;
	int price;
	String category;

	public Management(String item,int price,	String category) throws Exception {
		if(item==null||item.trim().isEmpty()) {
			throw new Exception("this cant be empty");
		}
		if(price<1) {
			throw new Exception("enter positive price");
		}
		if(category==null||item.trim().isEmpty()) {
			throw new Exception("this cant be empty");
		}
		this.item=item;
		this.price=price;
		this.category=category;
	}
	
	void display() {
		System.out.println("Item: ["+item+"], Price: ["+price+"], Category: ["+category+"]");
	}
}

public class Restaurant{
	public static void main(String[] args) throws Exception {
		Scanner sc= new Scanner(System.in);
		Management r=new Management(sc.next(),sc.nextInt(),sc.next());
		r.display();
	}
}
