class EcommerceWeb {
	
public static void main ( String Fields []) {


  String orderId = Fields[0];
  String productName = Fields[1];
  String quantity = Fields[2];
  String address = Fields[3];
  String phmNum = Fields[4];
  
  
  System.out.println("OrderId :"  + orderId );
  System.out.println("Product Name : " + productName);
  System.out.println("Quantity of Product : " + quantity);
  System.out.println("Address of Costumer : " + address);
  System.out.println("Phone Number : " + phmNum);
  
  Welcome();
  
  }
  static void Welcome() {
	  
	  
	  System.out.println(" ThankYou "  );
  
  }
}
  