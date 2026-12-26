package com.control.practice.driver;

import com.control.practice.ShoppingCart;

public class CartDiscount {

	public static void main(String[] args) {
		String productName = args[0];
		int amount = Integer.parseInt(args[1]);
		ShoppingCart cart = new ShoppingCart();
		int finalDiscont = cart.applyDiscount(productName, amount);

		System.out.println("Product Name : " + productName + "\nAmount :" + amount + "\nFinal Price After Discount :"
				+ finalDiscont);

	}

}
