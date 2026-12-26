package com.kodewala.loops;

public class PrintingCities {

	public static void main(String[] args) {
		//Initilize Arrays Index using String variable 
		String cities [] = {"Bangalore", "Karnataka", "Kolar","Srivivaspura", "Kollapur"};
		// reading array and printing the length
		System.out.println("Total elements of Index "+ cities.length);
		
		// check the condtion 
		for(int index=0; index<cities.length;index++) {
			//get an element 
			String curentElements = cities[index];
			
			if(curentElements.startsWith("K")) {
				System.out.println(curentElements);
			}
		}

	}

}
