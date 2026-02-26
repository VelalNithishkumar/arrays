package com.javaintro;

public class Student4 {
	int id;
	String name;
	long mobileNo;

	void displayStudentDetails() {
		System.out.println("Student id :" + id);
		System.out.println("student name :" + name);
		System.out.println("Student mobile no:" + mobileNo);

	}
	
	
	static void showDetails() {
		Student4 s1 = new Student4();
		s1.id = 24;
		s1.name = "mickey";
		s1.mobileNo = 7207253401L;
		s1.displayStudentDetails();

	
	
	}


	public static void main(String[] args) {
		showDetails();
	}

}
