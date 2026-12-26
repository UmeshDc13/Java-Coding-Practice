package com.kodewala.scanner.guessthenumber;

import java.util.Scanner;

public class GuessingNumber {

	public static void main(String[] args) {
		
		int GuessingNumber = 2;
		int userInput = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		
		while(GuessingNumber !=userInput) {
			 userInput = sc.nextInt();
			 if(GuessingNumber == userInput || userInput<=GuessingNumber) {
				 System.out.println("Congrtas");
			 }
			 else{
				 System.err.println("Better luck next time or please try again");
			 }
		}
		

	}

}
