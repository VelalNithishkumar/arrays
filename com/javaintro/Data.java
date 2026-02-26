package com.javaintro;

public class Data {
	char grade = 'a';

	byte age=22;
	short salary=20000;
	int workingDays=23;
	long mobileNumber=7569601142l;
	float height=5.9f;
	double price=334.00;

	void nithish () {
		System.out.println(grade);
		System.out.println(age);
		System.out.println(salary);
		System.out.println(workingDays);
		System.out.println(mobileNumber);
		System.out.println(height);
		System.out.println(price);
			
			
		}
		
		
		
	
	public static void main(String[] args) {
        Data d =new Data();
        d.nithish();
	}

}
