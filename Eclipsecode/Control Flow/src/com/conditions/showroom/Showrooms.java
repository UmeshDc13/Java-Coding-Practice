package com.conditions.showroom;

public class Showrooms {
	public int doCheckVechicles(String showRoomName,String carName, int price ) {
		int finalPrice = 0;
		
		if(price>0 && price<=100000) {
			finalPrice = price;
		}
		else if (price>100000 && price<=500000) {
			finalPrice = price - (price*5/100);
		}
		else if (price>500000 && price<=999999) {
			finalPrice = price-(price*6/100);
		}
		else if (price>999999 && price<=1500000) {
			finalPrice = price-(price*7/100);
		}
		else {
			finalPrice = price-(price*10/100);
		}
		return finalPrice;
	}

}
