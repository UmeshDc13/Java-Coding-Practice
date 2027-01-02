package com.Private.Modifiers;

public class BankMain {

	public static void main(String[] args) {
		BankProcess bank = new BankProcess();
		bank.deposit(1200.54);
		
		System.out.println("Amount Balance : " + bank.getBalance());

	}

}
