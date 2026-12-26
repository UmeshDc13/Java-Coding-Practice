class MonthlyExpensives 
  {

    public static void main ( String input[]) {
  
       String personName       = input[0];
	   int monthlyRent         = Integer.parseInt(input[1]);
	   int phoneBills          = Integer.parseInt(input[2]);
	   int householdAllowances = Integer.parseInt(input[3]);
	   int childernsExpensives = Integer.parseInt(input[4]);
	   int bikeExpensives      = Integer.parseInt(input[5]);
	   int travelExpensives    = Integer.parseInt(input[6]);
	   int mySalary            = Integer.parseInt(input[7]);
	   
	   int totalExpensives  = monthlyRent + phoneBills + householdAllowances + childernsExpensives + bikeExpensives + travelExpensives;
	   
	   double percantageofExpensives = ((double)totalExpensives/mySalary*100);
	   
	   
	   
	   System.out.println("Person Name          :" + personName);
	   System.out.println("Monthly Rent         :" + monthlyRent);
	   System.out.println("phoneBills           :" + phoneBills);
	   System.out.println("HouseHold Expensives :" + householdAllowances);
	   System.out.println("childernsExpensives  :" + householdAllowances);
	   System.out.println("Bike Expensives      :" + bikeExpensives);
	   System.out.println("Travel Expensives    :" + travelExpensives);
	   System.out.println("My Toatl Salary      :" + mySalary);
	   System.out.println("Total Expensives of Month :" + totalExpensives);
	   System.out.println("PercenatgeofExpensives    :" + percantageofExpensives );
	   
	   
	   
  
  }
  
}


