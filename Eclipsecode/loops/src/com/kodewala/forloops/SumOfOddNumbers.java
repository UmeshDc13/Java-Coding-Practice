package com.kodewala.forloops;

public class SumOfOddNumbers {

	public static void main(String[] args) {
		
		int[] numbers = {12,13,14,15,16,17};
		int sum =0;
		
		for(int index= 0; index <numbers.length; index++) {
			int currectOdd = numbers[index];
			
			if(currectOdd % 2 !=0) {
				sum = sum + currectOdd;// or sum += currentNumber
			}
		}
		System.out.println("Sum of odd Numbers :" + sum);

	}

}
