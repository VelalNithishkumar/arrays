package com.languagefundamentals.Methods;
import java.util.Scanner;
//with return type +with arguments
//WAP to get areas of circle,triangle,square&Rectangle
//area of circle:PI*r*r
//Area of triangle:0.5*base*height
// area of square :side *side
//area of rectangle:length *breadth

public class TestMethodsDemo5 {

	public static void main(String[] args) {
System.out.println("main method started");
TestMethodsDemo5 t=new TestMethodsDemo5();
Scanner sc =new Scanner (System.in);
//area of circle
System.out.println("enter radius value :");
 double radius = sc.nextDouble();
t.getAreaOfCircle(radius);
System.out.println("area of circle:"+t.getAreaOfCircle(radius));
//area of triangle
System.out.println("enter base:");
double base =sc.nextDouble();
System.out.println("enter height:");
double height =sc.nextDouble();

t.getAreaOfTriangle(base,height);
System.out.println("area of triangle:"+t.getAreaOfTriangle(base,height));
	}

	double  getAreaOfCircle(double r){
		double arcir=Math.PI*r*r;
		return arcir;
		
	
}
	double getAreaOfTriangle(double b,double h){
		double arTri=0.5*b*h;
		return arTri;	
	}
	double areaOfSquare(float side) {
		double arSqu=side*side;
		return arSqu;
	}
	double getAreaOfRectangle(double l,double b) {
		double arRec=l*b;
		return arRec;
	}
}