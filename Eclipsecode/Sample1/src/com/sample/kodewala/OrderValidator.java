package com.sample.kodewala;

public class OrderValidator {
	private boolean isValidOrderQuantity(int quantity) {
		return quantity > 0 && quantity <= 50;
	}

	public void processOrder(int orderQuantity) {
		if (isValidOrderQuantity(orderQuantity)) {
			System.out.println("Order Confirmed for quantity :" + orderQuantity);
		} else {
			System.out.println("Invalid Order Quantity" + orderQuantity + " please try b/w 0 to 50 ");
		}
	}

}
