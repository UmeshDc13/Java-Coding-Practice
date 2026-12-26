package com.kodewala.forloops;

public class Numbers {

	public static void main(String[] args) {
		int[] number = {23,65,65,55,56};
		
		for(int index=0; index<number.length; index++) {
		int totalMarks	= number[index];
		
			if(totalMarks>23) {
				System.out.println("He scored enough marks :" + totalMarks);
			}
		}

	}

}
