package com.javaintro;

public class Student1 {
	int studentId;
	String studentName;
	long mobileNo;

	void studentDetails() {
System.out.println("StudentId:"+studentId);
System.out.println("StudentId:"+studentName);
System.out.println("MobileNo:"+mobileNo);
	}
	
	static void showStudent(){
Student1 s =new Student1();
s.studentId=11;
s.studentName="nithish";
s.mobileNo=7569601144l;
s.studentDetails();		
	}

	public static void main(String[] args) {
showStudent();

	}

}
