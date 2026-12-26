class BillPayment {

  byte tries = 15;                    // -128/127
  short tip = 100;                    // -32,768/32,767
  int billAmount = 1500;              //  B
  long billNumber = 230944902302320L; //Last add L
  boolean isDone = true;              // true or false
  
  public static void main (String args []) {
  
	System.out.println("main(Starts)");
	
	//writing object for BillPayment class
	BillPayment billpayment = new BillPayment();
	
	// calling statement // calling showBills() method ;
	billpayment.showBills();
	
	System.out.println("main(ENNS)");
     
  
  }
  
  private void showBills() {
    
	System.out.println("Payment Tries :" + tries);
	System.out.println("Tip to Waiter :" + tip );
	System.out.println("Total BillAmt :" + billAmount);
	System.out.println("Bill Number   :" + billNumber);
	System.out.println("Boolean       :" + isDone);
	System.out.println("/////*\\\\");
	
  
  }

}
