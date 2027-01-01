package com.Logical.operators;

import java.util.Scanner;

public class DivisibleByThreeAndFive {
	//write a program to determine if a number is divisible by both 3 and 5 
	// using logical and realtional operatora

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Relational operator (==) checks if remainder is 0
        // Logical AND (&&) ensures BOTH conditions are true
        if (number % 3 == 0 && number % 5 == 0) {
            System.out.println(number + " is divisible by both 3 and 5.");
        } else {
            System.out.println(number + " is NOT divisible by both 3 and 5.");
        }

        sc.close();
    }
}
