package com.kodewala.whiles.loop.atm;

public class ModileRecharge {

	public static void main(String[] args) {
		int balance = 25;
		int dailyPlanCost = 12;
		int days = 0;
		
		while(balance>= dailyPlanCost) {
			balance -= dailyPlanCost;
			days++;
			
			System.out.println("Days : " + days + " Completee. remaining Balance :" + balance);
		}
        System.out.println("Total days plan lasted: " + days);
        System.out.println("Leftover balance: ₹" + balance);
        System.out.println( "Daily Plan Cost "+ dailyPlanCost);

	}

}
