package com.controlflow.room.driver;

import com.controlflow.room.service.MakeMyTripApp;

public class TripDiscount {
	/**
	 * 
	 * @param args
	 */

	public static void main(String[] args) {
		
		String enterRoomNumber = args[0];
		int price = Integer.parseInt(args[1]);
		MakeMyTripApp trip = new MakeMyTripApp();
		int finalPrice = trip.toCheckAvaialable(enterRoomNumber, price);
		
		
		System.out.println("Enter Room Number :" + enterRoomNumber 
				          + "\nPrice: " + price 
				          + "\nFinal Price :" + finalPrice);

	}

}
