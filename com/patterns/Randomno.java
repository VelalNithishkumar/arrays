package com.patterns;

import java.util.Random;
import java.util.Scanner;

public class Randomno {

	public static void main(String[] args) {
	int choice=3;
	Scanner sc=new Scanner(System.in);
	Random r=new Random();
	
	while(choice>0)
	{
		System.out.println("Enter the number 1-6");
		int yourno=sc.nextInt();
		int randomno=r.nextInt(6-1+1)+1;

		if(yourno==randomno)
		{
			System.out.println("you won");
			break;
		}
		else
		{
			choice--;
			System.out.println("try again");
			System.out.println("no of choices left: "+choice);
		}
	}
	if(choice  ==1)
	{
		System.out.println("last attempt ");
	}
	if(choice==0) {
		
		System.out.println("last lost");
		
	}

}
}