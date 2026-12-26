package com.conditions.driver;

import com.conditions.java.Products;

public class Driver {

	public static void main(String[] args) {
		
		String name = args[0];
		int quantity = Integer.parseInt(args[1]);
		
		Products prodt = new Products();
		prodt.isProductsAvil(name, quantity);

	}

}
