class RestorantOrder 
{  
   static String restourantName  = "UDUPI";
   String iteamName              = "Idle";
   int    orderQuantity          = 5;
   
   private boolean validateOrderQunatity(int qunatity) 
   {
   return qunatity >0 && qunatity<=50;
   }
    
   public void processOrder() 
   {
        System.out.println("Restaurant : " + restourantName);
        System.out.println("Item       : " + iteamName);
        System.out.println("Quantity   : " + orderQuantity);
		
	if(validateOrderQunatity(orderQuantity))
	{
        System.out.println("Status     : Valid order quantity.");
	}
	else 
	{
        System.out.println("Status     : Invalid order quantity (must be 1 to 50).");
		
	}
   }
}