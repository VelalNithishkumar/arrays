package com.javaintro;

public class Student {
	int rollNo;
	String name;
	float marks;
	boolean isPassed;
	void displayStudentDetails() {
		System.out.println("Student Roll no:"+rollNo);
		System.out.println("Student Name:"+name);
		System.out.println("Student Marks:"+marks);
		System.out.println("Student is Passed:"+isPassed);
	}

	public static void main(String[] args) {
Student s1=new Student();
 s1.rollNo=21;
 s1.name="nithish";
 s1.marks=6.6f;
 s1.isPassed=true;
 System.out.println("--------------------------------");
 
 Student s2=new Student();
 s2.rollNo=56;
 s2.name="ashok";
 s2.marks=10.00f;
 s2.isPassed=true;
 System.out.println("--------------------------------");
 Student s3=new Student();
 s3.rollNo=26;
 s3.name="sainadh";
 s3.marks=4.0f;
 s3.isPassed=false;
 System.out.println("--------------------------------");
 s1.displayStudentDetails();
 s2.displayStudentDetails();
 s3.displayStudentDetails();
 
 
 
	}

}
