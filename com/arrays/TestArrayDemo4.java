//write a programm to print total marks and average marks of a student 
package com.arrays;

public class TestArrayDemo4 {

	public static void main(String[] args) {
double []marks = {77,66,76,54,43,46};
double total=0;
double average =0;
for (int i =0;i<marks.length;i++) {
	System.out.println(marks[i]);
	total=marks[i]+total;
	average=total/marks.length;
	
}
System.out.println("total marks "+total);
System.out.println("average marks"+average);
	}

}
