package com.Private.Modifiers;

public class Main {

	public static void main(String[] args) {
		Private account = new Private();
		
		// accesing the public methos to deposite money
		account.deposit(100001);
		
		//Accessing the public method to get the balance
		System.out.println(" Balance :" + account.getBalance());
		
		// following lines will cause a complier-time error
		//account.balance = 5000;//cannot access private data member
		//account.updateBalance (5000); // cannot access private member

	}

}
