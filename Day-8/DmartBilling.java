class DmartBilling {

   //Static variables
   
   static String personName = "UMESH";
   static byte   age        = 24;                     // 1byte 8bits
   static short  fanPrice   = 25000;                  // 2byte 16bits
   static int    machinePrice = 350000;               // 4byte  34bits
   static long   billNumber   = 293824242424L;        // 8byte  68bits
   static float  sugarWeight  = 23.500f;              // 4byte 
   static double toalCalculate = 1224.948194802349d;  // 8byte
   static char   grade         = 'A';                 // 2byte
   static boolean isPaymentDone = true;
   
   public static void main ( String args []) {
   
    System.out.println("PersonName :" + personName + "\n" + 
                    	"Age : " + age + "\n" + 
						"Fan Price :" + fanPrice + "\n" + 
						"Machine Price :" + machinePrice + "\n" +
						"Bill Number :" + billNumber + "\n" +
						"Suagr Weight :" + sugarWeight + "\n" +
						" TotalCalculation :" + toalCalculate + "\n" +
						"Grade :" + grade + "\n" + 
						"Boolean :" + isPaymentDone );		
   
   }
   
}

//System.out.println("Bill Number :" + billNumber + "\n" + "Suagr Weight :" + sugarWeight + "\n" + " TotalCalculation :" + toalCalculate + "\n" );	
    //System.out.println("Grade :" + grade + "\n" + "Boolean :" + isPaymentDone);	
		//System.out.println("");