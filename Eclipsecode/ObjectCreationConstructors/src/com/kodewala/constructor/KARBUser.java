package com.kodewala.constructor;

public class KARBUser {
	
	//private String firstName ; // to print remove private
	//private String lastName;
	//private int balance;
	String firstName ;
	String lastName;
	int balance;
	
	public static int intrest_Rate = 12;
	
	public KARBUser(String _firstName, String _lastName, int _balance ) {
		
		this.firstName = _firstName;
		this.lastName = _lastName;
		this.balance = _balance;
		
	}
	

}
