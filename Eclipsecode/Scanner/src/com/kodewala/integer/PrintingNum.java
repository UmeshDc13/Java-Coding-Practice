package com.kodewala.integer;

public class PrintingNum {

	public static void main(String[] args) {
		int num[] = {1,2,3,4,5,6,7,8,9};
		
		// printing the number from index 0 
		//for(int index=0; index<num.length;index++)
		
		  // reverse the number using for loop
			for(int index=num.length-1; index>=0; index--) {
				System.out.print(num[index]);
		}
			// reverse the number using calculation
			//int result = num [num.length-1-index];
			//System.out.println(result);
			
		
			System.out.println("");// this will break the line and print next condition in other line
			
			for(int index = 0; index<num.length; index++) {
				System.out.print(num[index]);
			}

	}

}
