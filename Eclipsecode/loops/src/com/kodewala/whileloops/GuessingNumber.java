package com.kodewala.whileloops;

import java.util.Scanner;

public class GuessingNumber {

	public static void main(String[] args) {
		int userGuess = 0;
		int expectedNumber = 5;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number Try ur Luck! All the Best");
		
		while(userGuess != expectedNumber) {
			userGuess = sc.nextInt();
			
			if(userGuess == expectedNumber) {
				System.out.println("Congratulations! you guessed the correct number");
			}
			else {
				System.out.println("Bad luck! Try Again" );
			}
		}
		sc.close();

	}

}
