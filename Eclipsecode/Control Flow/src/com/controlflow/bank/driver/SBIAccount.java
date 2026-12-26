package com.controlflow.bank.driver;

import com.controlflow.bank.ATMAccounts;

public class SBIAccount 
{
	/**
	 * @author umesh
	 * @To Transfer money 
	 * @TotalAmount = 35k we want to transfer  under this amount 
	 * @param args
	 */

	public static void main(String[] args) 
	{
		String holderName = args[0];
		int amount = Integer.parseInt(args[1]);
		
		ATMAccounts account = new ATMAccounts();
		account.toTransfor(holderName, amount);
		

	}

}
