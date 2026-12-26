class Delivery {
   static Delivery del;


  public static void main ( String args []) {
  
  System.out.println("This is Delivery class");
  //Delivery del = new Delivery();
  del = new Delivery();
  del.showDeliveryInfo();
  
  
  }
  
  private void showDeliveryInfo() {
	  
  int num = 25;
  System.out.println("Item : Iphone");
  System.out.println("Delivery Date : 13th Nov 2026");
  System.out.println("Partner : ExpressBee");
  System.out.println("Number :" + num);
  
  }

}