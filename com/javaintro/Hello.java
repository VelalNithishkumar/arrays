package com.javaintro;

public class Hello {
	public static void hello() {
		System.out.println("hello guys good evening");
	}

	public static void main(String[] args) {

		System.out.println("main method started");

		Hello h = new Hello();

		hello();

		h.welcome();

		System.out.println("main method ended ");

	}

	public void welcome() {

		System.out.println("welcome to java world");

	}
}