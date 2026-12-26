class BankDetails1
{
	
	static BankDetails1 bank;  //Default values of non primitive data types are Null
	static int Amount ;
	static int Amount1 = 230239;
	
	public static void main (String args []) {
		
		System.out.println("This is main " + bank );
		
		bank = new BankDetails1();
		
		bank.showBalance();
		
		System.out.println("paidAmount:" + paidAmount);
		
		
	}
	
	private void showBalance() 
	{
		int paidAmount = 20000;
		System.out.println("ACcount Number: 289349246");
		System.out.println("Type : Saving");
		System.out.println("Fund : transfer");
		System.out.println("Transfer Amount :" + Amount);
		System.out.println("Transfer1:" + Amount1 );
		//System.out.println("paidAmount:" + paidAmount);
		
		
	}
}