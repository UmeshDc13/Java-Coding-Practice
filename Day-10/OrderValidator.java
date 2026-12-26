class OrderValidator
{
	// requirment 1 & 2 : method tovalidate orderQuantity , restrictes to the class only('private');
  private boolean isValidOrderQunatity(int quantity)
  {
  return quantity > 0 && quantity <= 50;	
  }

   public void processOrder1(int orderQuantity){
		
		if(isValidOrderQunatity(orderQuantity)) {
			System.out.println("Order Confirmed for quantity :" + orderQuantity);
		}
		else {
			System.out.println("Invalid Order Quantity :" + orderQuantity + " please try between 1 and 50");
			
		}
	
	
}
}