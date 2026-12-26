class TripExpensives
 {
	// Declaring Variables 
 byte fuelCost = 100;// -128 to +127
 short foodExpensives = 3000;
 int  budject  = 5000;
 double percentage = 60.00;
 
 public static void main (String args[])
 {  
 
    System.out.println("Main() start");
	 
    TripExpensives trip = new TripExpensives(); // creating a object of TripExpensives class 
	
	trip.printAccountBalance();//calling satement --> calling printAccountBalance() method
	
    System.out.println("Main () Ends");
	
 
 
 }
 private void printAccountBalance() 
 {
 System.out.println("Fuel Cost :" + fuelCost);
 System.out.println("Food Expensives :" + foodExpensives);
 System.out.println("Total Budject :" + budject);
 System.out.println("Percentage Money used :" + percentage);
 
 
 }
 
  
}