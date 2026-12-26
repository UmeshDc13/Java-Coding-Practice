package com.conditions.java;

public class Products {

	public void isProductsAvil(String name, int quantity) {
		int stock = 23;
		
		if (quantity <= stock) 
		{
			System.out.println(name + " Allowed to place Order");
		} 
		else 
		{
			System.out.println(name + " We dont not have enough order Quantity" + quantity);
		}
	}

}
