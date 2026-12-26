package com.operation.oder;

public class Driver {

	public static void main(String[] args) {
		int userAge = Integer.parseInt(args[0]);

		int minage = 20;
		int maxage = 60;

		boolean result = (userAge > minage) || (userAge <= maxage);
		System.out.println(result);
	}

}
