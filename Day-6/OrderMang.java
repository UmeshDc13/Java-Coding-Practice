class OrderDetails 

{
	//main method is string 
 public static void main(String  input [] ) 
  
 {
 
	 String orderId  = input[0];
	 String itemName = input[1];
	 String qunatity = input[2];
   //converting String to Integer (Integer.parseInt(in[]);
   // y we are converting Bec String cannot take the values to calculate String dont know how to calculate values
	 int price = Integer.parseInt(input[3]);
	 int gst  = Integer.parseInt(input[4]);
	 int discountPrice = Integer.parseInt(input[5]);
	 
    int totalPrice = price + gst - discountPrice;
	              // 20000 + 18  - 18 =  20000;
 
	 System.out.println("orderID          : " + orderId);
	 System.out.println("itemName         : " + itemName);
	 System.out.println("Product Quantity : " + qunatity);
	 System.out.println("price of Product : " + price);
	 System.out.println("GST              : " + gst);
	 System.out.println("totalPrice       : " + totalPrice);
	 
 
 
  }
  
  }
  
  