package com.conditions.showroom.diver;

import com.conditions.showroom.Showrooms;

public class ShowroomDriver {

	public static void main(String[] args) {
		String showRoomName = args[0];
		String carNAme = args[1];
		int cost = Integer.parseInt(args[2]);
		
		Showrooms driver = new Showrooms();
		int afterDiscount = driver.doCheckVechicles(showRoomName, carNAme, cost);
		
		System.out.println("Welcome To Our Showroom Sir...... ");
		
		System.out.println("Show Room Name :" + showRoomName + "\nCar Name :" + carNAme 
				+ " \nCost :" + cost + "\nAfter All Discount: "+ afterDiscount);
		
		System.out.println("Thank You  sir  For visting our showRoom" + "\nAnd Congrats for new car");

	}

}
