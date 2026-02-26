package com.javaintro;

public class Cricketer {
	// step1 Declaration
	// static
	static int countryId;
	static String countryName;

	// non static or instance

	int jerseyNo;
	String cricketerName;

	public static void main(String[] args) {

		System.out.println("Welcome to Indian Cricket Team");
		nithish();

		Cricketer vk = new Cricketer();
		Cricketer msd = new Cricketer();
		Cricketer jaddu = new Cricketer();

		// step 2initialization
		countryId = 91;
		countryName = "India";
		vk.jerseyNo = 18;
		vk.cricketerName = "Virat Kohli";
		msd.jerseyNo = 07;
		msd.cricketerName = "mahendhra singh dhoni";
		// step3 accessing static data directly
		System.out.println("Country ID:" + countryId);// 0
		System.out.println("Country name:" + countryName);// null
		Cricketer n = new Cricketer();
		n.nithish();
//	Creating objects of a class
//   LHS :cricketer is a class name&virat is a Reference Variable for an object
//	RHS: new is a keyword to create objects with the help of constructors,Cricketer()is a constructor
		System.out.println("Jersey no:" + vk.jerseyNo);
		System.out.println("Cricketer name:" + vk.cricketerName);
		System.out.println("jersey no:" + msd.jerseyNo);
		System.out.println("Cricketer name:" + msd.cricketerName);

		jaddu.jerseyNo = 11;
		jaddu.cricketerName = "jadeja";
		System.out.println("jerseyNo:" + jaddu.jerseyNo);
		System.out.println("crickterName:" + jaddu.cricketerName);
		Cricketer nithish = new Cricketer();
		nithish.jerseyNo = 44;
		nithish.cricketerName = "nihuuuu";
		System.out.println(nithish.jerseyNo);
		System.out.println(nithish.cricketerName);
		Cricketer nithishuu =new Cricketer();
		nithishuu.jerseyNo=7843;
		nithishuu.cricketerName="nikhil";
		System.out.println(countryId);
		System.out.println(countryName);
		System.out.println(nithishuu.jerseyNo);
		System.out.println(nithishuu.cricketerName);
	}

	static void nithish() {

}
}