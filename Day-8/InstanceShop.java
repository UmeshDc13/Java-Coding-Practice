class InstanceShop 
{
// Instance VAriables 
// we want to create  class object In  main Method or method 

  byte quantity      = 23;
  short extraCups    = 10;
  int   teaAmount    = 460;
  long  billNumber   = 8479847947294829828L;
  boolean isPaid     = true;
  //
  static float intrestRate1 = 6.2534349675f;
  static double percentage1 = 16.2534349675d;
  
  
  public static void main (String args[]) {
	
    System.out.println("Main(STARTS)");
	
	// creating a object for InstanceShop class
	InstanceShop instance = new InstanceShop();
	// calling statement // calling teaShop Method
	instance.teaShop();
	
	
    System.out.println("Main(ENDS)");	  
  }
  
   private void teaShop(){
	   
	   
    System.out.println(" Quantity :" + quantity);	
    System.out.println(" Extracups:" + extraCups);	
    System.out.println(" TeaAmount:" + teaAmount);	
    System.out.println(" BillNumber:"+ billNumber);	
    System.out.println(" Boolean   :"+ isPaid);	
    System.out.println("");	
	System.out.println(" Another Intrest1   :" + intrestRate1);
	System.out.println(" Another percentage1:" + percentage1);
	   
	   
   }



}