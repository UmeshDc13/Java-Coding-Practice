package com.kodewala.practices.room;

public class Work {
	
	public int genatareBill(int amount, int gst) {
		int totalAmount = amount + (amount * gst )/100;
		return totalAmount;
	}

}
