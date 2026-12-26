
public class App {

	public static void main(String[] args) {
		
//		int quantity = 5;
//		boolean result = quantity >1 && quantity <=5;
//		
//		System.out.println("Allow you to make order :" + result);
		
		// you can write two ways 
		
		int orderQunatity = Integer.parseInt(args[0]);
		System.out.println("Allow you to make order :"+ (orderQunatity>1 && orderQunatity<=6));

	}

}
