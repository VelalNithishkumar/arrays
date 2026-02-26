package com.loops;
import java.util.Scanner;
public class StrongNumber {

	public static void main(String[] args) {

			Scanner sc=new Scanner(System.in);
			System.out.println("Enter a number");
			int n=sc.nextInt();
			int sum=0;
			int temp=n;//145
			while(n!=0)
			{
				int fact=1;
				int r=n%10;//
				   for(int i=1;i<=r;i++)
				   {
					  fact=fact*i;
				   }
				   n=n/10;//
				   sum=sum+fact;
			}
			if(sum==temp)
			{
				System.out.println("Strong no:"+temp);
			}
			else
			{
				System.out.println("Entered no is not strong:"+temp);
			}
				
	}

}
