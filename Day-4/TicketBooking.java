class MovieTickets {
public static void main(String args []) {
    
	String customerName = args[0];
	String movieName    = args[1];
	String thearterName = args[2];
	String showTime     = args[3];
	String seatNumber   = args[4];
	String ticketPrice  = args[5];
	
	System.out.println("Customer Name : "  + customerName );
	System.out.println("Movie Name    : "  + movieName);
	System.out.println("Thearter Name : "  + thearterName);
	System.out.println("Show Timming  : "  + showTime);
	System.out.println("Seat Number   : "  + seatNumber);
	System.out.println("Ticket Price  : "  + ticketPrice);
	
	bookingConfirmed();
	
	
 }
 
 static void bookingConfirmed() {
	System.out.println("Movie Ticket Booked Succefull ");
	System.out.println("Enjoy The Movie ");
  
  }

}
