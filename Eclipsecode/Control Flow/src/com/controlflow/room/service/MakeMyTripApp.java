package com.controlflow.room.service;
/**
 * 
 */
public class MakeMyTripApp 
{
	/**
	 * 
	 * @param enterRoomNo
	 * @param amount
	 * @return
	 */
	public int toCheckAvaialable(String enterRoomNo, int amount) {
		int finalAmount =0;
		if(amount>0 && amount<=500) {
			finalAmount = amount;
		}
		else if (amount>500 && amount<=1000) {
			finalAmount = amount -(amount*5)/100;
		}
		else if(amount>1000 && amount<=2000) {
			finalAmount = amount -(amount*25)/100;
		}
		else {
			finalAmount = amount -( amount*90)/100;
			
		}
		return finalAmount;
		
	}

}
