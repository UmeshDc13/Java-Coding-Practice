package com.Default.Modifiers;
//same package
public class Order {

	public static void main(String[] args) {
		
		// creating object for Customer class
		Customer com = new Customer();
		
		//access Default access members with in the same package
		com.sayHello("Kodewala");
		
		// calling default variable to here 
		System.out.println("Customer Name : " + com.customerName);
		

	}

}
