package com.Default.Modifiers;

public class BlinketMain {

	public static void main(String[] args) {
		BlinketOrder order = new BlinketOrder();
		
		order.conformOder(true);
		System.out.println( " Person Name : " +order.personName);
		System.out.println(" Order ID :  " +order.oderId);
		

	}

}
