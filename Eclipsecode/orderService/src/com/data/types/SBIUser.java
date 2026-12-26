package com.data.types;

public class SBIUser {
	String name = "Umesh DC";
	byte age = 25; // 1byte 8 bits 127 to -128
	short minBalance = 5000; // 2byte 16 bits
	int accountBalance = 500000; // 4 byte 32 bits
	long trnsactionId = 23902942094949l; // 8 byte 64 bits
	float intrest = 7.5f; // 4 bytes 32 bits
	double gst = 18; // 8 bytes 64bits
	char done = 'S'; // 2 bytes 16 bits
	boolean isTransactionDone = true;

	public static void main(String[] args) {
		SBIUser sbi = new SBIUser();
		sbi.printAccountDetails();

	}

	private void printAccountDetails() {

		System.out.println("name :" + name);
		System.out.println("age :" + age);
		System.out.println("minBalance :" + minBalance);
		System.out.println("accountBalance :" + accountBalance);
		System.out.println("trnsactionId :" + trnsactionId);
		System.out.println("intrest :" + intrest);
		System.out.println("gst :" + gst);
		System.out.println("Boolean :" + done);
		System.out.println(isTransactionDone);
	}

}
