package com.kodewala.forloops;

public class CountEvenNumbers {
	
	public static void main(String[] args) {
		int[] numbers = {23,24,25,26,27,28};
		int evenCount =0;
		
		for(int index = 0; index <numbers.length; index++) {
			int evenindex = numbers[index];
			
			if (evenindex % 2 ==0) {
				 evenCount++;
				
			}
		}
		System.out.println("Total Even Count :" + evenCount);

	}

}
