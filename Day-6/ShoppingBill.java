class ItemLists 
  {
  
  public static void main ( String input[]) {
  
   String customerName = input[0];
   int groceries       = Integer.parseInt(input[1]);
   int clothes         = Integer.parseInt(input[2]);
   int electronicBill  = Integer.parseInt(input[3]);
   int kitchenItems    = Integer.parseInt(input[4]);
   int cosmetics       = Integer.parseInt(input[5]);
   int footwear        = Integer.parseInt(input[6]);
   int shoppingBudget  = Integer.parseInt(input[7]);
   
   
   int totalBill = groceries + clothes + electronicBill + kitchenItems + cosmetics + footwear ;
   
   double percentageUsed = ((double)totalBill/shoppingBudget * 100);
   
   
   
   
   System.out.println("Customer Names :" + customerName);
   System.out.println("Groceries      :" + groceries);
   System.out.println("Clothes        :" + clothes);
   System.out.println("Electronic Bill:" + electronicBill );
   System.out.println("Kitchen Items  :" + kitchenItems);
   System.out.println("Cosmetics      :" + cosmetics);
   System.out.println("Footwear       :" + footwear);
   System.out.println("shoppingBudget :" + shoppingBudget);
   System.out.println("totalBill      :" + totalBill);
   System.out.println("PercentageUsed :" + percentageUsed);
   
   
   
  }


  }