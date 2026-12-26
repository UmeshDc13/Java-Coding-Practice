package com.kodewala.method;

public class ECommerce {
	

	  public static double calculateFinalPrice(double originalPrice,
			  double discountPercentage)
	  {
		  // calculating percentage (1000 * 12%)/100 = 120
	        double discountAmount = (originalPrice * discountPercentage) / 100;
	        
	        // this formula aslo works 
	        //double discountAmount =originalPrice - (originalPrice * discountPercentage) / 100;

	        //      880 finalprice = 1000-120/ = 880
	      double finalPrice = originalPrice - discountAmount;
	        return finalPrice;	
	}

}

