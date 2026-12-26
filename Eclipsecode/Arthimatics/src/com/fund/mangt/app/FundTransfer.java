package com.fund.mangt.app;

public class FundTransfer {

	public static void main(String[] args) {
		    String transactionId = "TXN20261217001";
	        long fromAccount = 1204249247049049L;
	        long toAccount = 9876543210987654L;
	        String beneficiaryIfsc = "SBIN0004321";
	        String transferMode = "IMPS";
	        double senderBalance = 10000.00;
	        double amount = 2500.75;
	        double transferFee = 0.0;
	        boolean isOtpVerifed = true;
	        
	        double totalDebit = amount + transferFee;
	        String status;
	        
	        if(isOtpVerifed && amount >0 && senderBalance >= totalDebit) {
	        	senderBalance -=totalDebit;
	        	status = "Success";
	        }
	        else {
	        	status = "Failed";
	        }
	        System.out.println("Txn ID: " + transactionId + " (" + transferMode + ")");
	        System.out.println("Status: " + status);
	        System.out.println("Remaining Balance: " + senderBalance);
	   

	}

}
