package com.kodewala.forloop.pattern;

public class Triangle {

	public static void main(String[] args) {
//		 Right-Angled Star Triangle (4 Rows)
		
		int rows = 4;
		for(int row=1; row<=rows; row++) {
			for(int col = 1; col <=row; col++) {
				System.out.print("* ");
			}
			System.out.println();// move to the next line after each row
		}
		int rows1 = 4;

		for (int row = rows1; row >=1; row--) {
		    for (int col = 1; col <= row; col++) {
		        System.out.print("* ");
		    }
		    System.out.println(); // move to the next line after each row
		}

	}

}
//• row = 1: Inner loop runs 1 time (col <= 1) → prints *  → System.out.println() drops to a new line.
//• row = 2: Inner loop runs 2 times (col <= 2) → prints * *  → drops to a new line.
//• row = 3: Inner loop runs 3 times (col <= 3) → prints * * *  → drops to a new line.
//• row = 4: Inner loop runs 4 times (col <= 4) → prints * * * *  → drops to a new line.
