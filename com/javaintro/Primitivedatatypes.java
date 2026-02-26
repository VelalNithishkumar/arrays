package com.javaintro;

import java.math.BigInteger;

public class Primitivedatatypes {
//	declaration

//	1byte=8bits,the range we can store it inside the short is -128 tp 127
//	Note:All the number values from rhs is by default int
//	Type mismatch :cannot convert into to byte 
//	-128 -127 -126........0 1 2 3 4 5 6.......127
	BigInteger bd = new BigInteger("688948948948941894189489498648948944849848454447");
	BigInteger bc = new BigInteger("688948948948941894189489498648948944849848454445");

	byte b = (byte) 129; // explicit type casting->big data type values to low data type values
	short s = (short) 32768;
//	for short datatype : 2 bytes =16 bits , the range we can store it inside the short is -32768 to 32767
//	type mismatch cannot convert int to short
	int i = 2147483647;
	int i1 = 'f';
//	4bytes =32 bits ,the range we can store it inside the int is -21 4748 3648 to214748 36 47
//	 the literal 21447483648 is out of range
	long l = 9223372036854775807L;
//	long :
//	8byte=64bits, the range we can store it inside the long 9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
//	errror:the literal 9223372036854775807 of type long is out of range
	float f = 5984894894894894894494848494684486849f;
	float f1 = 'g';// Implicit type casting :converting small data types to big datatypes

//	float 
//	the range we can store after decimal is 5-6decimal points
//by default all decimal numbers from rhs is double
//	in float after the literal we want to put f , here f means floating point

	double d = 0587854646.546546651651165165165165165165161616165116516511545849849848;
//
	char c = 'A';
	char c1 = 85;// ASCII int can convert to char
	char c2 = 65535;
//	char c3="a"
	char c4 = '\u0040';
	boolean boo;

	public static void main(String[] args) {
		System.out.println("main method started");
		Primitivedatatypes t1 = new Primitivedatatypes();
		System.out.println("byte value:" + t1.b);
		System.out.println("short value:" + t1.s);
		System.out.println("int value:" + t1.i);
		System.out.println("int i1 value:" + t1.i1);
		System.out.println("long value:" + t1.l);
		System.out.println("float value:" + t1.f);
		System.out.println("double value:" + t1.d);
		System.out.println("char value:" + t1.c);
		System.out.println("char c1  value:" + t1.c1);
		System.out.println("char c2 value:" + t1.c2);
		System.out.println("char c4 value:" + t1.c4);
		System.out.println("boolean value:" + t1.boo);
		System.out.println("Float f1:" + t1.f1);
		System.out.println(t1.bd);
		System.out.println(t1.bc);
		System.out.println("substraction of two big integers:" + t1.bd.subtract(t1.bc));
		if (t1.boo) {
			System.out.println("java is simple");

		}

	}

}
