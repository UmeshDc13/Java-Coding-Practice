package com.sample.staticvariable;

public class Banking {
	static String bankName = "Karnataka Bank";
	static int intrest = 18;

	 String holderName;
	 int checkBalance;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Banking aac1 = new Banking();
		aac1.holderName = "Umesh";
		aac1.checkBalance = 123;

		Banking acc2 = new Banking();
		acc2.holderName = "Chandrakala";
		acc2.checkBalance = 126;

		System.out.println(" Bank Name :"+bankName +"\n"+"Holder Name: "+ aac1.holderName 
				+"\n"+"Balance: "+ aac1.checkBalance+"\n" +"Intrest"+ intrest);
		
		System.out.println("..........................................................");
		
		System.out.println(" Bank Name :" + bankName+"\n" +"Holder Name: "+ acc2.holderName 
				+"\n"+"Balance: "+ acc2.checkBalance +"\n"+ "Intrest"+ intrest);

	}

}
