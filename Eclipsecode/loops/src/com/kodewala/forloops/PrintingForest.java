package com.kodewala.forloops;

public class PrintingForest {

	public static void main(String[] args) {
		/**
		 * @using for loop for find array of index  
		 */
		//array index - allow to store similar types of element as a unit;
		String[] forests = {"Bandipur", "Nagarhole", "Dandeli", "Kudremukh", "Sundarbans",
				"Jim Corbett", "Kaziranga", "Gir", "Kanha", "Silent Valley","Bannerghatta"};
		
		System.out.println("Show Index Values of i:" + forests.length);
		//task : find the forests starts we letter whatever u want.
		
		for(int index=0; index<forests.length; index++) {
			//getting elements from array
			String currentforest = forests[index];
			
			if(currentforest.startsWith("B")) {
				System.out.println(currentforest);
			}
		}
	}

}
