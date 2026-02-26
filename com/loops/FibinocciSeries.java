package com.loops;

import java.util.Scanner;

public class FibinocciSeries {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number ");
		int pos =sc.nextInt();
		
		
		int n1 = 0;
		int n2 = 1;
		int sum = 0;
		if(pos==1||pos==2) {
			System.out.println(pos);
			return;
		}
			for (int i=2;i<=pos;i++) {
				sum=n1+n2;
				n1=n2;
				n2=sum;
						
		}
			System.out.println(sum);
		}
	}


