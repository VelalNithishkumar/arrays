package com.javaintro;
 
import java.math.BigInteger;
import java.math.BigDecimal;

class Monkey {
}

public class Objectdatatypes {
	String name = "nithishjava";
	String name1 = new String("vcube");
//note:converting primitive data types to wrapper object data types is known as auto boxing
	Integer i1 = 100;// int to Integer
//	note:converting wrapper object data types to primitive data types is known as auto unboxing
	int i2 = i1;
	Character c1 = 'C';
	Long l = 5435535553445L;
	BigInteger bi = new BigInteger("435434545345435434345");
	BigDecimal bd;
	Monkey d;

	public static void main(String[] args) {
		System.out.println("main method started");

		Objectdatatypes t2 = new Objectdatatypes();
		System.out.println(t2.name);
		System.out.println(t2.name1);
		System.out.println(t2.i2);
		System.out.println(t2.c1);
		System.out.println(t2.l);
		System.out.println(t2.bi);
		System.out.println(t2.bd);
		System.out.println(t2.d);

	}
}
//Objectdata types :
//1)predefined
//         normal object datatypes  :strings ,arrays ,biginteger ,big  decimal etc.......
//           wrapper object datatypes: these are from java.lang package
//        	           Byte,Short,Integer,Long,Float,Double,Character,Boolean
//2)user defined datatypes:user defined data types are the datatypes created by
//the programmer to store and manage data in a structured way according to application requirements
//examples:Animal,Employee,Student,Cricketer  
