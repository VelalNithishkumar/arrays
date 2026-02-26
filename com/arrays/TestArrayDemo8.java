package com.arrays;

public class TestArrayDemo8 {
	public static void main(String[] args) {
	int []arr= {21,34324,32,34,342,1,4,45};
	int sum=0;
	for (int i=0;i<arr.length;i++) {
		sum=sum+arr[i];
		System.out.println(arr[i]);
	}
	System.out.println(sum);
	}
}
