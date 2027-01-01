package com.Logical.operators;

public class Logical {

	// logical operators
	// &&, Logical AND : returns true when both the condtions or true
	// || ,Logical OR : returns true if one logic is correct
	// ! , logical Not : retuen true when the condition is false vice - versa
	public static void main(String[] args) 
	{
		boolean a = true;
		boolean b = false;
		// Use `int` for numbers, not `boolean`
        int c = 10;
        int d = 20;
		
		System.out.println("A && B : " + (a&&b));
		System.out.println("A || B : " + (a||b));
		System.out.println(" ! B   : " + !(b));
		
		// Combine number comparisons using && and ||
        System.out.println("(c > 5) && (d > 15) : " + (c > 5 && d > 15));   // true
        System.out.println("(c > 15) || (d > 15): " + (c > 15 || d > 15));  // true
 
		

	}

}
