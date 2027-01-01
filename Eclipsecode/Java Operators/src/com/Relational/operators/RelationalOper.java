package com.Relational.operators;

public class RelationalOper {
     // == equal operations
	// > Greater then operator
	// < less then operator
	// != not equals operator
	// <= lessthen or equals
	// >= greaterthen or Equals
		
	public static void main(String[] args) 
	{
		 int adui = 10000;
		 int honda = 20000;
		 int bmw = 10000;
		
		System.out.println("Adui == Honda :" + (adui==honda));
		System.out.println("Adui > Honda : " + (adui > honda));
		System.out.println("Adui < Honda : " + (adui < honda));
		System.out.println("Adui != Honda : " + (adui != honda));
		System.out.println("Adui <= Honda : " + (adui <= honda));
		System.out.println("Adui >= Honda : " + (adui >= honda));
		System.out.println("Adui == bmw : " + (adui == bmw));

	}
}