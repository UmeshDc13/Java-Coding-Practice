package com.blinket.order;

public class Blinket {

	public static void main(String[] args) {
		
		OrderItems items = new OrderItems();
		items.doTransactions("Phone", 2, 100000, "Iphone", 18);
		
		// too run comand prompt run as configuration
		//int gst = Integer.parseInt(args[0]);
		//System.out.println("GST :" + gst);
		
	}

}
