package com.sample;

import java.util.Scanner;

public class Studentsmarks {

	public static void main(String[] args) {
		System.out.println("main method started ");
		int i = 0;

		Scanner sc = new Scanner(System.in);
		System.out.println("enter number of students ");
		int n = sc.nextInt();
		int marks[] = new int[n];
		while (i < n) {
			System.out.println("enter marks of student " + (i + 1));
			marks[i] = sc.nextInt();
			i++;
		}
		int highest = marks[0];
		int lowest = marks[0];
		int sum = 0;
		int average = 0;

		for (i = 0; i < n; i++) {
			sum = sum + marks[i];
			System.out.println("marks of student" + (i + 1) + marks[i]);
			if (marks[i] < lowest) {
				lowest = marks[i];

			}
			if (marks[i] > highest) {
				highest = marks[i];
			}

		}
		average = sum /n;
		System.out.println("highest marks" + highest);
		System.out.println("lowest marks" + lowest);
		System.out.println("average marks " + average);
	}

}