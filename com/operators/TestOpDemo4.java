package com.operators;

//unary operators  + - ++ --
public class TestOpDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		int a = 5;
		int b = 6;
		System.out.println(-a);//unary minus 
		System.out.println(+b);//unary minus
		
		
        System.out.println("**********************");
        System.out.println(a++);//5 -->6 :a = a+1
        System.out.println(++a);//7 a =a+1
        System.out.println(++a);//8
        System.out.println(a++);//8-->9
        
        System.out.println("***********");
        System.out.println(++b);
        System.out.println(++b);
        System.out.println(b++);
        System.out.println("B value :"+b);
        
        
        
        System.out.println("***********");
        System.out.println(a--);//9-->8 a=a-1
        System.out.println(--a);
        System.out.println(--b);
        System.out.println(b--);
        System.out.println(--b);
        System.out.println("A value :"+a);
        System.out.println("B value "+b);
        

        System.out.println(a++ + b++ + a-- + b--);
        System.out.println(a);
        System.out.println(b);
        System.out.println(++a + ++a +b++ + a++ + b++ + a++);//45










	}

}
