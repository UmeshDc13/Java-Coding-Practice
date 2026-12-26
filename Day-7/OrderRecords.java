class OrderRecords {
   
    byte itemCount        = 125; //-128 to 127
    short discountAmount  = 70;  // -36,000 to 36,000
    int totalAmount       = 80000; //B
    long orderId          = 101; //needs L at the end if u have a long numbers
	boolean isPaid        = true;
    //double taxPercent     
   
  public static void main (String args []) {
  
   System.out.println("main(StartS)");
   
   // Creating a object for OrderRecords
   OrderRecords orderrecords = new OrderRecords();
   
   // calling statement // calling printOrderDetails(); Method
   orderrecords.printOrderDetails();
   
   System.out.println("main(ENNS)");
    
  
  
  }
  
  private void printOrderDetails() {
  
   System.out.println("Item Count :" + itemCount);
   System.out.println("Discount Amount :" + discountAmount);
   System.out.println("Total Amount :" + totalAmount);
   System.out.println("Order ID :" + orderId);
   System.out.println("Boolean :" + isPaid);
   System.out.println("");
   
  
  }



}