package com.kodewala.integer.forr;

public class TicketFare {

	public static void main(String[] args) {
		int fares[] = {12,24,45,64,13,6,8,35,9};
		int totalCollections=0;
		int highFareCount =0;
		
		for(int index=0; index<fares.length; index++) {
			int  currentFare =fares[index];
			
			// counting or adding total fares in index 
			totalCollections += currentFare;
			
			// c
			if(currentFare >25) {
				highFareCount++;
			}
		}
		System.out.println("Total Collections " + totalCollections);
		System.out.println("High Fare Counts " + highFareCount);
		

	}

}
