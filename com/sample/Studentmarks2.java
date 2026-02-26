package com.sample;

import java.util.Scanner;

public class Studentmarks2 {

	public static void main(String[] args) {
System.out.println("main method started");
Scanner sc =new Scanner (System.in);
System.out.println("enter number of students");

int n=sc.nextInt();
int i=0;

int marks2[]=new int [n];
while (i<n) {
	System.out.println("enter marks of student"+(i+1));
	
	marks2[i]=sc.nextInt();

	i++;
	
	
}
int highestmarks=marks2[0];
int lowestmarks=marks2[0];
int sum=0;
int average=0;
for(i=0;i<n;i++) {
	System.out.println("marks of student "+(i+1)+" "+marks2[i]);
	sum=sum+marks2[i];
	if(marks2[i]<lowestmarks) {
		lowestmarks=marks2[i];
		
	}
	
	if(marks2[i]>highestmarks) {
		highestmarks=marks2[i];
		
		
	}
	
	
	
	
}
average=sum/n;
System.out.println("highest marks :"+highestmarks);
System.out.println("lowest marks "+lowestmarks);
System.out.println("average marks "+average);
	}

}
