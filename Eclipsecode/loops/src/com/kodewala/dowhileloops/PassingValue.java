package com.kodewala.dowhileloops;

public class PassingValue {

	public static void main(String[] args) {
		int num = Integer.parseInt(args[0]);
		
		do {
			System.out.println("Run first Check Later :"+ " User Input :" + num);
		}
		while(num>15);

	}

}
