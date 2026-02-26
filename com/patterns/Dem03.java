package com.patterns;

import java.util.Random;
import java.util.Scanner;

public class Dem03 {

	public static void main(String[] args) {
		int choice=3;
      Random r=new Random();
      Scanner sc=new Scanner(System.in);
      while (choice>0) {
    	  int random=r.nextInt(6-1+1)+1;
    	  System.out.println("enter a number");
    	  int yourno=sc.nextInt();
    	  if(yourno==random) {
    		  System.out.println("you win ");
    		  break;
    	  }
    	  else{  
    		  choice--;
    		  System.out.println("try again ");
    		  System.out.println("no of choices left:"+choice);
    		  
    		  }
    	  if(choice==0) {
    		System.out.println("you lost");  
    	  }
    	  
      }
      
	
	}
}