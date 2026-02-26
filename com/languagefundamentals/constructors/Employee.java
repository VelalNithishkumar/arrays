package com.languagefundamentals.constructors;

public class Employee {
	int eid;
	String ename;
	double salary;
	int age;

	Employee() {
      this(100);
		System.out.println("no arg constructor ");
		eid = 100;
		ename = "unknown";
		salary = 100000;
		age = 18;

	}

	Employee(int eid) {
		System.out.println("one arg constructor called");
		this.eid = eid;
	}

	Employee(int eid, String ename) {
		this(eid);
		System.out.println("two arg constructor called");
		this.ename = ename;
	}

	Employee(int eid, String ename, double salary) {
		this(eid,ename);
		System.out.println("three arg constructor called");
		this.salary = salary;
		
	}

	Employee(int eid, String ename, double salary, int age) {
		this(eid,ename,salary);
		System.out.println("four arg constructor called");
		this.age= age;
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Employee e1 = new Employee();
		e1.display();
		Employee e2 = new Employee(101);
		e2.display();
		Employee e3 = new Employee(102, "srikanth");
		e3.display();
		Employee e4 = new Employee(103, "nithish", 60000.00);
		e4.display();

		Employee e5 = new Employee(104, "mohith", 400000.00, 22);

		e5.display();
	}

	void display() {
		System.out.println("Employee id :" + eid);
		System.out.println("Employee name :" + ename);
		System.out.println("employee salary" + salary);
		System.out.println("employee age " + age);
	}
}
