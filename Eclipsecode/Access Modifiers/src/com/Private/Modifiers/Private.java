package com.Private.Modifiers;

public class Private 
{
		// private data member/variable 
		 private double balance;
		
		//private method 
		private void updateBalance(double amount) {
			this.balance += amount;
		}
		// public methos to access private methods
		public void deposit(double amount) {
			if(amount>0) {
				// accesing private method within a class 
				updateBalance(amount);
				System.out.println(" Deposit Succesfull : Current Balane : " + amount);
			}
		}
		public double getBalance() {
			return balance;
		}

	}