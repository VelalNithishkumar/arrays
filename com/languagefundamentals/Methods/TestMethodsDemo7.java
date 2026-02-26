package com.languagefundamentals.Methods;

public class TestMethodsDemo7 {
	void addition() {
		System.out.println("addtion method called ");
		int a = 10;
		int b = 35;
		int c = a + b;
		System.out.println(c);
	}

	void subtraction() {
		System.out.println("subtraction method called");
		int a = 22;
		int b = 333;
		System.out.println(b - a);
	}

	void multiplication() {
		System.out.println("multiplication method called");
		int a =3333;
		int b=2;
		System.out.println(a*b);
	}

	public static void main(String[] args) {
		TestMethodsDemo7 t=new TestMethodsDemo7();
		t.addition();
		t.multiplication();
		t.subtraction();
		

	}

}
