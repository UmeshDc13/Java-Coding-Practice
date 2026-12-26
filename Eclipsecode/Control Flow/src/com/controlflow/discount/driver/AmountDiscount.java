package com.controlflow.discount.driver;

import com.controlflow.discount.Discounting;

public class AmountDiscount {

	public static void main(String[] args) {
		
		int price = Integer.parseInt(args[0]);
		Discounting dis = new Discounting();
		int finalPrice = dis.applyDiscount(price);
		
		System.out.println("Fare :" + price + "And after Discount " + finalPrice );

	}

}
