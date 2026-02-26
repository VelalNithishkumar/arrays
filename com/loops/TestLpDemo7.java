package com.loops;

//write a java programm to print mathtable
import java.util.Scanner;

public class TestLpDemo7 {
public static void main() {
	Scanner sc =new Scanner (System.in);
	System.out.println("enter which number math table you want ");
	int n=sc.nextInt();
	System.out.println("enter upto where you want to print ");
	int s =sc.nextInt();
	for(int i=1;i<=s;i++) {
		System.out.println(n+"X"+i+"="+n*i);
		
	}
}
}