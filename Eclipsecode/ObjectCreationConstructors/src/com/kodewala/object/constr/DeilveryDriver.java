package com.kodewala.object.constr;

public class DeilveryDriver {

	public static void main(String[] args) {

		// DeliveryApp step = new DeliveryApp();// this object calling no args
		// constructor

		DeliveryApp step1 = new DeliveryApp("Umesh", 101, 20);// calling constructor
		// expected 3 parameters(String,int,int)

		DeliveryApp step2 = new DeliveryApp("BTM 2nd Stage", 2000, false);
		
		
		System.out.println("Name : " + step1.name + "\nOrderID : " +step1.orderId + "\nTotalItem :  " + step1.itemList);
		
		System.out.println("Address : " + step2.address + "\nAmount : " + step2.amount + "\nBollean : " + step2.ifPaymentDone);
		

	}

}
