package com.operation.oder;

public class ItemOder {
	
	public static void main(String[] args) {
		
		if (args.length == 0) {
            System.out.println("Please pass a quantity as a command-line argument.");
            return;
        }

        int quantity = Integer.parseInt(args[0]);

        if (quantity >= 1 && quantity <= 6) {
            System.out.println("Get an order");
        } else {
            System.out.println("Please try between 1 and 6");
        }
        
        
    }
}
	








// 