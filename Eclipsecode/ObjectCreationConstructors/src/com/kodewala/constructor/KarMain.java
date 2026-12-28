package com.kodewala.constructor;

public class KarMain {

	public static void main(String[] args) {
		KARBUser user1 = new KARBUser("Umesh", "DC", 1200);
		KARBUser user2 = new KARBUser("Pradeep", "reddy", 100);
		KARBUser user3 = new KARBUser("Raju", "Bhai", 10);
		
		System.out.println(user1.firstName+","+ user1.lastName + "," +user1.balance +","+ user1.intrest_Rate );
		System.out.println(user2.firstName+","+ user2.lastName + "," +user2.balance +","+ user2.intrest_Rate );
		System.out.println(user3.firstName+","+ user3.lastName + "," +user3.balance +","+ user3.intrest_Rate );

		//System.out.println(user1);

	}

}
