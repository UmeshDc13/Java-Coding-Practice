package com.variables.staticvariables;

public class CarDiscount {

	public static void main(String[] args) {
		String carName = "BMW";
		int price = 2000;
		int discount = 10;
		
		
		int afterDiscount = price - (price*discount)/100;
		
		System.out.println("CarName : " + carName);
		System.out.println("ActualPrice : " + price);
		System.out.println("Discount% : " + discount);
		System.out.println("Final Price After Discount : " + afterDiscount);
		
		CarDiscount dis = new CarDiscount();
		int sumCalculation = dis.calculateSum(21, 20);
		
		System.out.println("Calculation of Sum : " + sumCalculation);
	}
	int calculateSum(int a , int b) {
		int sum = a + b;
		return sum;
		
	}

}
