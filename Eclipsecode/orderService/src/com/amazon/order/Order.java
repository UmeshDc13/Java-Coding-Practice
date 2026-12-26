package com.amazon.order;

public class Order {
	
	public void placeOrder(String itemName, String desc, int price, 
			String address, int gst) {
		
		int finalPrice = price + (price*gst)/100;
		System.out.println(itemName);
		System.out.println(desc);
		System.out.println(price);
		System.out.println(address);
		System.out.println(gst);
		System.out.println(finalPrice);
	}

}
