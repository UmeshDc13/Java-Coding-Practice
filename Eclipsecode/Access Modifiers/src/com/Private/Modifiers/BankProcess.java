package com.Private.Modifiers;

public class BankProcess {
	
	private  String name = "Umesh";
	private  double balance;
	
	private void updateBalance(double amount) {
		this.balance += amount;
	}
	public void deposit(double amount) {
		if(amount>0) {
			updateBalance(amount);
			System.out.println("Amount Deposite Succesfully : " + amount);
			System.out.println("Person Name : " + name);
		}
	}
	
	public double getBalance() {
		return balance;
	}

}
