 public class OrderProcess
{
	public static void main( String args[])
	{
		OrderValidator order = new OrderValidator();
		order.processOrder1(5);
		order.processOrder1(-1);
		
		
	}
}