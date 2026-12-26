package com.sample.kodewala.order;

import com.sample.kodewala.OrderValidator;

public class OrderDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OrderValidator valid = new OrderValidator();

		valid.processOrder(5);

		valid.processOrder(0);

		valid.processOrder(50);

	}

}
