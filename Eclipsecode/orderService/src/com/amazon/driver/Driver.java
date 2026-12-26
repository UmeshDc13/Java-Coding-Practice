package com.amazon.driver;

import com.amazon.order.Order;

public class Driver {

	public static void main(String[] args) {
		Order order = new Order();
		order.placeOrder("Iphone", "This is the version 20",
				100000, "BTM 2nd Stage, Kodewala", 20);

	}

}
