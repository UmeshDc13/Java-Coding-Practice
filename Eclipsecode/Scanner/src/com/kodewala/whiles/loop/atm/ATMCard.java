package com.kodewala.whiles.loop.atm;

import java.util.Scanner;

public class ATMCard {

	public static void main(String[] args) {
		int correctPin = 1919;
		int userInput = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter ATM Pin ");
		
		while(correctPin!=userInput) {
			userInput=sc.nextInt();
			if(userInput == correctPin) {
				System.out.println("Welcome to your Account");
			}
			else {
				System.out.println("Please Enter Correct Pin");
			}
		}

	}

}
