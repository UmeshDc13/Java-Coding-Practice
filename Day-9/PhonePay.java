class PhonePay {
	static  double addIntrest = 34.93;
	String name = "Umesh D C";
	int totalAmount = 40000;
	String toPay = "vinod";
	int amount = 10000;
	double  addtotal = totalAmount + addIntrest;
	
	void doTransaction() {
		
		
		System.out.println("Person Name :" + name );
		System.out.println("Total Amount:" + totalAmount + "Intrest " + addIntrest);
		System.out.println("To pay      :" + toPay);
		System.out.println("Amount      :" + amount + "Intrest " + addIntrest);
		System.out.println(" Total Amount :" + addtotal);
		
		
	}
}