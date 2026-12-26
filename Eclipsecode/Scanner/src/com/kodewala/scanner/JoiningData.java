package com.kodewala.scanner;

import java.util.Scanner;

public class JoiningData {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name");
		String name = sc.next();
		
		System.out.println("Enter Last Name");
		String lastName = sc.next();
		
		System.out.println("Enter weight");
		int weight = sc.nextInt();
		
		System.out.println("Enter Height");
		double height = sc.nextDouble();
		
		
		System.out.println("If you u r okay for this t/f");
		boolean conform = sc.nextBoolean();
		
		System.out.println("Enter Gender");
		char  gender = sc.next().charAt(0);
		sc.nextLine();
		
		System.out.println("Height in byte ");
		byte height1 = sc.nextByte();
		
		System.out.println("Name : " + name + "Last Name : " + lastName + " \nWeight " + weight
				+ "\nHeight : " + height + "\nConformation : " + conform + "\ngender : " + gender 
				+ "\nnHeight : " + height1);
		

	}

}
