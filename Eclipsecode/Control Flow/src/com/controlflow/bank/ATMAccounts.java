package com.controlflow.bank;

public class ATMAccounts 
{
	/**
	 * 
	 * @param holderName
	 * @param amountToWithDraw
	 */
	public void toTransfor(String holderName, int amountToWithDraw) {
		
		int totalBalance = 35000;
		
		if(amountToWithDraw <= totalBalance) {
			System.out.println("holderName  :"+ holderName +"\nTotal Balance :" 
		           + totalBalance +"\nAmount to WithDraw :" + amountToWithDraw);
		}
		else {
			System.out.println("holderName  :"+ holderName +"\nTotal Balance :"  
		 + totalBalance + "\nThere is no Sufficent Balance please try Under 35k :" + amountToWithDraw);
		}
		int afterWithDraw = totalBalance - amountToWithDraw;
		System.out.println("Balance :" + afterWithDraw);
	}

}
