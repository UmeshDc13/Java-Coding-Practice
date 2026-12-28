package com.kodewala.method;

public class FruitsPriceDisc 
{
	public static int fruitsList(String fruitName, int fruitPrice, int discountPercent) {
        int finalPrice = fruitPrice - (fruitPrice * discountPercent) / 100;
        return finalPrice;
    }

}
