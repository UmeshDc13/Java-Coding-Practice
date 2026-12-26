class SBIBank 
{
	
	static String name ;
	static int amount;
	static double intrestRate = 12.00;
	
	public static void main (String args []) {
		
		SBIBank acct1 = new SBIBank();
		acct1.name = "Umesh DC";
		acct1.amount = 120000;
		//acct1.intrestRate ;
		
		
		SBIBank acct2 = new SBIBank();
		acct2.name = "Chandrakala";
		acct2.amount = 1000000;
		//acct2.intrestRate ;
		
		// Changing the static variable affects every object
		SBIBank.intrestRate = 8.00;
       
		
		
		
		System.out.println("Account 1 :" + acct1.name  + "\n" + acct1.amount + "\n" + intrestRate);
		System.out.println("Account 2 :" + acct2.name + "\n" + acct2.amount + "\n" + intrestRate);
		
		
		
	}
}