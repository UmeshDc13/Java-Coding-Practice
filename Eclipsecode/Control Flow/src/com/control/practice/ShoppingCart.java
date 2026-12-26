package com.control.practice;

public class ShoppingCart {
	public int applyDiscount(String productName, int amounttopay) {

		int finalPrice = 0;

		if (amounttopay > 0 && amounttopay <= 500) {
			finalPrice = amounttopay;
		} else if (amounttopay > 500 && amounttopay <= 1000) {
			finalPrice = amounttopay - (amounttopay * 5) / 100;
		} else if (amounttopay > 1000 && amounttopay <= 5000) {
			finalPrice = amounttopay - (amounttopay * 5) / 100;
		} else {
			System.out.println("Cart value should be Under 5000");
		}

		return finalPrice;
	}

}
