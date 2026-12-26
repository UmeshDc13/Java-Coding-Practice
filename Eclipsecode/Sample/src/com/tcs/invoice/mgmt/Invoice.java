package com.tcs.invoice.mgmt;

public class Invoice {
	public int genarateInvoice(int gst, int amount) {
		System.out.println("Invoic.genarateInvoice()...");
		int finalAmount = amount + (amount + gst) / 100;
		return finalAmount;

	}

}
