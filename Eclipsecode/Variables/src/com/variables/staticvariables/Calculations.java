package com.variables.staticvariables;

public class Calculations {
	public static void main(String[] args) {
		Calculations calculations = new Calculations();
		
		 int totalSum = calculations.sumCalculation(10, 20);
		 System.out.println( " Addtion : " +totalSum);
		 
		 int totalSud = calculations.sudCalculation(20, 30);
		 System.out.println(" Substaction : " +totalSud);
		 
		 double totalDiv = calculations.division(20, 30);
		 System.out.println(" Div : " + totalDiv);
		 
		 int totalMulti = calculations.multiplication(13, 10);
		 System.out.println(" Multiply : " + totalMulti);
		
		
	}
	
	int sumCalculation(int a, int b) {
		int sum = a + b;
		return sum;
	}
	int sudCalculation(int c, int d) {
		int sud = c-d;
		return sud;
	}
	double division(double i, double j) {
		double divide = i/j;
		return divide;	
	}
	int multiplication(int k, int m) {
		int multiple =  k * m;
		return multiple;
	}
	

}
