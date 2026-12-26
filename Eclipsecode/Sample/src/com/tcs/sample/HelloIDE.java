package com.tcs.sample;

import com.tcs.invoice.mgmt.Invoice;

public class HelloIDE {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("This is the first code using in IDE ");
		// IDE stands for Integrated Development Environment.

		Invoice inv = new Invoice();
		int result = inv.genarateInvoice(8, 2300);
		System.out.println("Total amount to be paid :" + result);

	}

}
