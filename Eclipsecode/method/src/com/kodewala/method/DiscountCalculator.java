package com.kodewala.method;

public class DiscountCalculator {

    // Method that calculates and returns the final price after discount
    public static double calculateFinalPrice(double originalPrice, double discountPercentage) {
        double discountAmount = (originalPrice * discountPercentage) / 100;
        double finalPrice = originalPrice - discountAmount;
        return finalPrice;
    }

    public static void main(String[] args) {
        String productName = "Wireless Headphones";
        double price = 2500.00;
        double discount = 20.0; // 20% off

        double finalPrice = calculateFinalPrice(price, discount);

        System.out.println("Product: " + productName);
        System.out.println("Original Price: ₹" + price);
        System.out.println("Final Price after " + discount + "% discount: ₹" + finalPrice);
    }
}