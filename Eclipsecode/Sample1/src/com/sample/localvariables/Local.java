package com.sample.localvariables;

public class Local {
	public static void main(String[] args) {
		System.out.println("this is local variables Declared in side a method");
		Local c = new Local();
		c.OnlineApps();

	}

	private void OnlineApps() {
		// TODO Auto-generated method stub
		String name = "Amazon";
		String productName = "watch";
		

		System.out.println("App Name :" + name);
		System.out.println("Product Name :" + productName);

	}

}
