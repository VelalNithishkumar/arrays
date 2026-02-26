package com.loops;

import java.util.Scanner;

public class TestLpDemo8 {

	public static void main(String[] args) {
Scanner sc=new Scanner (System.in);
System.out.println("enter number ");
int n=sc.nextInt();
System.out.println("enter where");
int s =sc.nextInt();
for (int i =1;i<=s;i++) {
	System.out.println(n+"X"+i+"="+n*i);
	
}
	}

}
