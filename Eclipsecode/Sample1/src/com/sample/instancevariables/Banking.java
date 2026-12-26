package com.sample.instancevariables;

public class Banking {
	String name = "SBI";
	int amount  = 2000;
	String person;
	int acctNum;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Banking bank = new Banking();
		bank.doTransactio();

	}
	void doTransactio() {
		System.out.println("Bank Name :" + name);
		System.out.println("Amount :" + amount);
		System.out.println("Person Name:" + person);
		System.out.println("Account Number :" + acctNum);
	
		
	}

}
