class BusTickets {
public static void main (String args[]) {
   
   String passengerName = args[0];
   String phoneNumber   = args[1];
   String fromCity      = args[2];
   String toCity        = args[3];
   String ticketPrice   = args[4];
   String seatNumber    = args[5];
   
   
	System.out.println("Passenger Name : " + passengerName);
	System.out.println("PhoneNumber    : " + phoneNumber);
	System.out.println("From City      : " + fromCity);
	System.out.println("To City        : " + toCity);
	System.out.println("Ticket Price   : " + ticketPrice);
	System.out.println("seatNumber     : " + seatNumber);
    
	
	ticketConfired();
   
}

   static void ticketConfired() {
	System.out.println("Your Ticket Got Confirmed! ");
	}
	
}
	
   
