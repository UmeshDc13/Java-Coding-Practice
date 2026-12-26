package com.blinket.order;

public class OrderItems {
	public void doTransactions(String itemName, int quantity, int price, String brandName,int gst) {
		
		int totalAmount = price + (price*gst)/100;
		System.out.println(itemName);
        System.out.println(quantity);
        System.out.println(price);
        System.out.println(brandName);
        System.out.println(gst);
        System.out.println(totalAmount);
	}

}
