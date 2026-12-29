package com.Object.Constructor2;

public class KodewalaDriver {

	public static void main(String[] args) {

		KodewalaAdmis admiprocess1 = new KodewalaAdmis("Umesh DC", "9380376619", "umesh@gmail.com", "BTM 2nd stage");

		KodewalaAdmis admiprocess2 = new KodewalaAdmis("Umesh DC", 30000, 2000);

		System.out.println("Kodewala Admission Form _______@#$%! ");

		System.out.println("Name : " + admiprocess1.name + "\nPhoneNumber : " + admiprocess1.contNumb + " \nEmail : "
				+ admiprocess1.email + " \nAddress : " + admiprocess1.address);

		System.out.println("Fees Structure and Discount_^_*_^");

		System.out.println("Name : " + admiprocess2.name + " \nCourse Fees : " + admiprocess2.fees
				+ " \nDiscount price : " + admiprocess2.discount);
		
		int finalfees = admiprocess2.fees - admiprocess2.discount;
		System.out.println("Final Fees After Discount : " + finalfees);

	}

}
