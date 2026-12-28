package com.kodewala.method;

import java.util.Scanner;

public class fruitsDrive {

	  public static void main(String[] args) {
		  
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.println("Enter Fruit1 Name");
	        String fruit1 = sc.next();
	        System.out.println("Enter Fruit1 Price");
	        int fruit1price = sc.nextInt();
	        
	        System.out.println("Enter Fruit2 Name");
	        String fruit2 = sc.next();
	        System.out.println("Enter Fruit2 Price");
	        int fruit2price = sc.nextInt();
	        
	        int fruit1AfterDiscount = FruitsPriceDisc.fruitsList(fruit1, fruit1price, 23);
	        int fruit2AfterDiscount = FruitsPriceDisc.fruitsList(fruit2, fruit2price, 2);
	    
	        System.out.println( "actualPrice : " + fruit1price + " Final Price : " + fruit1 + " : " + fruit1AfterDiscount);
	        System.out.println( "actualPrice : " + fruit2price + " Final Price : " + fruit2 + " : " + fruit2AfterDiscount);
	        
	        sc.close();
	    }
}
