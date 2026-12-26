package com.kodewala.sample;

public class Invoice {
	public int genatreInvoice(int amount, int gst) {
		int finalResult = amount + (amount * gst) / 100;
		return finalResult;

	}
}
