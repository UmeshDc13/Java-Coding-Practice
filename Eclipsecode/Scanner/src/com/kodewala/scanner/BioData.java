package com.kodewala.scanner;
import java.util.Scanner;

public class BioData {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your Name :");
		String name = sc.nextLine();
		
		System.out.println("Enter u r Last Name");
		String lastName = sc.next();
		sc.next();
		
		System.out.println("Enter your Height");
		double height = sc.nextDouble();
		
		System.out.println("pls enter your room Num");
		int roomNum = sc.nextInt();// hit enter
		//
		// if add sc.next(); its skips the next line and enter to next line input 
		// where u have sc.nextLine();
		// If you want to keep sc.next() (or sc.nextInt()), add an extra sc.nextLine(); 
		// right after it to consume the leftover newline
		
		System.out.println("Enter your age ");
		String age = sc.next();
		
		System.out.println("Enter your Email: ");
		String Email = sc.next();
		
		System.out.println("Name :" + name + "\nLast Name:" + lastName +" \nHeight: " + height 
				 + "\nRoom number :" + roomNum + " \nEmail :" + Email + " \nAge: " + age );
	}

}
