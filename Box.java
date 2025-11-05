package com.codegnan.OOPsBasic;

public class Box {
	//instance variables
	double width;
	double height;
	double depth;
	//default constructor
	public  Box() {
		System.out.println("Box Constructor");
		width=20;
		depth=3.0;
		height=4.0;
	}
	//parameterized constructor
	public Box(double width,double depth,double height) {
		this.depth=depth;
		this.height=height;
		this.width=width;
	}
	
	public Box(Box obj) {
		
	}
	
	public double volume() {
	return width*depth*height;
	}
	
	public static void main(String[] args) {
		Box mybox1=new Box();
		System.out.println(mybox1.volume());
		 mybox1.width=5.0;
		 mybox1.height=3.0;
		 mybox1.depth=2.0;
		System.out.println(mybox1.volume());
		
		
		Box mybox2=new Box();
		 mybox2.width=5.0;
		 mybox2.height=31.0;
		 mybox2.depth=2.0;
		System.out.println(mybox2.volume());
		
		Box mybox3=new Box(2.0,10,3.0);
		System.out.println(mybox3.volume());
		
		Box mybox4=new Box(mybox3);
		System.out.println("copy constructor : "+mybox4.volume());
	}
}
