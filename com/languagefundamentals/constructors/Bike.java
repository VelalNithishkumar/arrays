package com.languagefundamentals.constructors;
//about this and super keyword
// super class or base class or parent class
class Vehicle {
	String name = "tata";
	String model;
	String brand;
	double price;

	public static void main(String[] args) {
		System.out.println("main method started from sdf vehicle");
	}

	void hi() {
		System.out.println("hii mr nithish ");
	}

}

//sub class or derived class or child class
public class Bike extends Vehicle {
	String name = "v cube -tata";

	public static void main(String[] args) {
		System.out.println("main method started from bike");
		Bike b1 = new Bike();
		b1.show();

	}

	void hi() {
		System.out.println("hi mohith");
	}

	void show() {
		super.main(null);
		System.out.println(model);
		System.out.println(brand);
		System.out.println(price);
		System.out.println(super.name);
		System.out.println(this.name);
		super.hi();
		this.hi();
	}
	
}
