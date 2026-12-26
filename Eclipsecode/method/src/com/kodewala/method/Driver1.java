package com.kodewala.method;

import java.util.Scanner;

public class Driver1 {
	public static void main(String[] args) {
		
		Scanner sc =   new Scanner(System.in);
		
		System.out.println("Enter Price: "  );
		 int  price = sc.nextInt();
		 
		System.out.println("Discount Price perct%: ");
		int discount = sc.nextInt();
		
		ECommerce ecom = new ECommerce();
		 double finalResult = ecom.calculateFinalPrice(price,discount) ;
		 
		 System.out.println("After Discount :" +finalResult);

	}

}
