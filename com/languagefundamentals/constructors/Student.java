package com.languagefundamentals.constructors;

//constructors 1
public class Student {
	int sid;
	String sname;
	int age;

//no arg constructor
	Student() {
		System.out.println("no arg constructor called");
        sid=101;
        sname ="nithish";
        age=21;
	}
Student (int sid,String sname,int age){
	System.out.println("parameterized constructor called");
}
	public static void main(String[] args) {
		System.out.println("main method started");
		Student s = new Student();
        
		System.out.println(s.sid);
		System.out.println(s.sname);
		System.out.println(s.age);
		
		Student s1=new Student(32,"fdf",23);
		System.out.println(s1.sid);
		System.out.println(s1.sname);
		System.out.println(s1.age);
		System.out.println("main method ended");
	}

}
