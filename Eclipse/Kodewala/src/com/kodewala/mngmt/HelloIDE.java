package com.kodewala.mngmt;

import com.kodewala.sample.Invoice;

public class HelloIDE {

	public static void main(String args[]) {
		Invoice voice = new Invoice();
		int result = voice.genatreInvoice(1444, 14);

		System.out.println(" this is the total Amount :" + result);
		System.out.println("this is my first Eclipse code to write ");

	}
}
