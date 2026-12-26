package com.kodewala.scanner.luck;
import java.util.Scanner;

public class LuckDraw {

	public static void main(String[] args) {
		int luckNumber = 15;
		int numberUserInput = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your luck Number");
		
		//while loop while executes until the statement get correct
		while(luckNumber!= numberUserInput) {
			numberUserInput = sc.nextInt();
			
			if(luckNumber == numberUserInput) {
				System.out.println("Congrrts you won the lottery");
			}
			else {
				System.err.println("Better luck next Time " + " Try Again");
			}
		}
		
	

	}

}
