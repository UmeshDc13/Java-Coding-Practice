package com.kodewala.practices.room.own;

import com.kodewala.practices.room.Work;

public class Execute {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Work w = new Work();
		int totalAmount = w.genatareBill(200, 8);
		System.out.println(totalAmount);
		System.out.println();

	}

}
