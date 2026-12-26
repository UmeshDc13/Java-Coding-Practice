package com.kodewala.forloops;

public class PrintingFruites {

	public static void main(String[] args) {
		String fruites[] = {"apple", "banana", "anaras", };
		System.out.println("Print Array Index Of i :" + fruites.length);
		
		for(int index=0;index<fruites.length; index++ ) {
			String currentFruits = fruites[index];
		
		if(currentFruits.endsWith("a")) {
			System.out.println("Fruits :" + currentFruits);
		}
		}
	}

}
