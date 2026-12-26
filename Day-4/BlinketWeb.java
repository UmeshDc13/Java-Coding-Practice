class BlinkitSite {
	
	public static void main (String Process []) {
		
		String loginId      = Process[0];
		String phoneNumber  = Process[1];
		String otpPassword  = Process[2];
		String selectItem   = Process[3];
		String checkPrice   = Process[4];
		String placeOrder   = Process[5];
		String address      = Process[6];
		
		System.out.println("Enter LoginId        :" + loginId );
		System.out.println("Enter PhoneNumber    :" + phoneNumber);
		System.out.println("Enter Otp/password   :" + otpPassword);
		System.out.println("SelectItems          :" + selectItem);
		System.out.println("Check the price      :" + checkPrice);
		System.out.println("Place Order          :" + placeOrder);
		System.out.println("Enter Address        :" + address);
		
		//Calling Method
		ComformedOrder();
		
		}
		
static void ComformedOrder() {
	System.out.println("//......//");
	System.out.println("Order Got Placed ");
	System.out.println("Thankyou For The Shopping ");
	System.out.println("Have a NiceDay!!@");
	
	}
}

