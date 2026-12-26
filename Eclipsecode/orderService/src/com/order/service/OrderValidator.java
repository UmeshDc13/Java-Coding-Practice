package com.order.service;

public class OrderValidator {
	static String hotelName = "UDUDPI";
	String itemName;
	String itemName1;
	
	private boolean isValidOderQuantity(int quantity) {
		return quantity >0 && quantity <=50;
	}
	public void processOrder(int orderQuantity) {
		if(isValidOderQuantity(orderQuantity)) {
		System.out.println("Order confirmed :" + orderQuantity);
		
	}
		else {
			System.out.println("Is Not valid Order :" + orderQuantity + ": Please try b/w 0 to 50");
		}
	}
		public void printOrderSummary() {
	        System.out.println("Hotel: " + hotelName + " | Items: " + itemName + ", " + itemName1);
	    }
	public static void main(String[] args) {
		OrderValidator per1 = new OrderValidator();
        per1.itemName = "Dosa";
        per1.itemName1 = "Tea";
        per1.printOrderSummary();
        per1.processOrder(1);

        System.out.println("--------------------------------");

        OrderValidator per2 = new OrderValidator();
        per2.itemName = "Idli";
        per2.itemName1 = "Coffee";
        per2.printOrderSummary();
        per2.processOrder(51);

}
	
}