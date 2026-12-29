package com.kodewala.object.constr;

public class BankingApp {
	String accountNo;
	String pin;
	int amount;
	int otp;
	
	public  BankingApp(String _accountNo,String _pin, int _amount) {
		this.accountNo = _accountNo;
		this.pin = _pin;
		this.amount = _amount;
	}
	
	public  BankingApp(int _otp, int _amount, String _accountNO) {
		
		this.otp = _otp;
		this.amount = _amount;
		this.accountNo = _accountNO;
		
	}

}
