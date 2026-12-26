package com.account.mangt.app;

public class AccountMngt {
	static String bankName = "Karnataka Bank";

	public static void main(String[] args) {
		String acctHolderName = "Umesh D C";
		String phNumber = "9380376619";
		String aadharCard = "aadhaar_card.pdf";
		int aadharSize = 120;
		String panCard = "pan_card.pdf";
		String photo = "photo.jpg";
		int photoSize = 80;
		int age = 25;
		String accountType = "Saving Account";
		boolean kycVerified = true;
		int accountBalance = 5000;

		boolean openAccount = age >= 18 && kycVerified && accountBalance > 500;
		boolean documents = aadharCard.endsWith(".pdf") && aadharSize < 128 && panCard.endsWith(".pdf")
				&&photo.endsWith(".jpg") && photoSize < 100;

		System.out.println("Bank Name :" + bankName);
		System.out.println(" Holder Name :" + acctHolderName);
		System.out.println("Phone Number :" + phNumber);
		System.out.println("Account Type :" + accountType);
		System.out.println("To Open Account eligible :" + openAccount);
		System.out.println("Uploded documents Perfect :" + documents);
		System.out.println(
				"Everthing Is Correct We can open account And we send fourther Details to ur Phone Number Thank you");
		System.out.println("IF you Dont have This Documnets Please try Again Thank you@");

	}

}
