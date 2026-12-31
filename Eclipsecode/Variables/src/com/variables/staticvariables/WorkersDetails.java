package com.variables.staticvariables;

public class WorkersDetails {
	// instance variables 
	String name;
	int age;
	int salary;
	
	//  Method only to update values
	void  personsDetails(String n, int a, int s) {
		name = n;
		age = a;
		salary = s;
		
		//  Method only to update values
		//System.out.println("Name : " + name + "\nAge : " + age + "\nSalary : " + salary);
		
	}
	
	void displayDetails() {
        System.out.println("Name   : " + name + "\nID     : " + age + "\nSalary : " + salary);
    }

	public static void main(String[] args) {
		
		// creating object to initial the values
		//Set initial values and display
		//WorkersDetails details = new WorkersDetails();
		
		//details.personsDetails("Umesh", 25, 150000);
		//details.displayDetails();
		
		// after update details
		//WorkersDetails details = new WorkersDetails();
		//details.personsDetails("reddy", 24, 230000);
		//details.displayDetails();
		
      WorkersDetails details = new WorkersDetails();
        
        // Set initial values and display
        details.personsDetails("Umesh", 101, 150000);
        details.displayDetails();

        // Update again later and display
        System.out.println("--- After Update ---");
        details.personsDetails("Umesh", 101, 175000);
        details.displayDetails();
		

	}

}
