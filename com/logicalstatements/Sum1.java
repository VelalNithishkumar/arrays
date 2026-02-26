package com.logicalstatements;

import java.util.Scanner;

public class Sum1 {

	public static void main(String[] args) {
 Scanner sc=new Scanner(System.in);
 System.out.println("enter a number :");
 
 
 int n=sc.nextInt();
 while(n>9) {
	 
	 int sum=0;

	 while(n!=0) {
		   int r=n%10;
		   n=n/10;
		   sum=sum+r; 
		 }
	 n=sum;
		 
 }
 if(n==1)
 {
	 System.out.println("magic no"+n); 
 }
 else
 {
	 System.out.println("not a magic no");
 }
 
 
	}

}
