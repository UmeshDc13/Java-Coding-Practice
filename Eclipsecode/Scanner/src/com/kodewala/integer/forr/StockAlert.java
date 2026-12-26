package com.kodewala.integer.forr;

public class StockAlert {

	public static void main(String[] args) {
		int stock[] = {12,24,34,10,24,20};
		
		for(int index=0; index<stock.length; index++) {
			int currentStock = stock[index];
			
			if(currentStock>8) {
				System.out.println("Stock Avaialble index : " + index + " Current Stock : " + currentStock);
			}
			else {
				System.out.println("Out of Stock");
			}
		}

	}

}
