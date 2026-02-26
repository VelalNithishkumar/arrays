package com.languagefundamentals.Methods;
class Student{
	int sno;
	String sname;
}

public class TestMethodsDemo6 {
	Student getStudent(){
		Student s =new Student();
		s.sno =18;
		s.sname="virat";
		return s;
	}

	public static void main(String[] args) {
System.out.println("main method started");
TestMethodsDemo6 t =new TestMethodsDemo6();
t.getStudent();
	}

}
