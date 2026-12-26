class Banking
{
 static float  percentage  = 90.193219239131933F;	
 static double  intrestRate = 12.9339439595576476477466d;
 static float   discount   = 12.9827382382383F;
 static double  ammt      = 100.234230492309205920520233d;

    public static void main (String args [] ) 
    {
      // this is all local variable values should want to provide or else it will complie it will through error
	  // local variable should be inside the method 
	  String bankAccotName = "Umesh"; 
      int amount = 20000;
      char gender = 'M';
	  char grade = 'A';
	  char accountActive = 'S';
	  char acctType   = 'p';
	  
	  System.out.println(" instAccotName :" + bankAccotName);
	  System.out.println(" Amount :" + amount);
	  System.out.println(" Gender :" + gender);
	  System.out.println(" grade :" + grade);
	  System.out.println(" accountActive :" + accountActive);
	  System.out.println(" Account type :" + acctType);
	  System.out.println(" intrestRate :" + intrestRate);
	  System.out.println(" discount :" + discount);
	  System.out.println(" percentage :" + percentage);
	  System.out.println(" Amount :" + ammt);
	  
	  
	  
}

}