
public class Items {

	public static void main(String[] args) {

		// int order = 20;

		int order = Integer.parseInt(args[0]);

		if (order > 1) {
			if (order < 6) {
				System.out.println("your order got placed succefully" + order);
			}

			else {
				System.out.println("Please try in b/w 1 to 6 Thankyou @" + order);
			}

		}

	}
}
