
public class BlinketOder {

	public static void main(String[] args) {
		BlinketOder order = new BlinketOder();
		order.checkItems();

		int orders = Integer.parseInt(args[0]);

		int minoder = 1;
		int maxorder = 20;

		boolean placed = (orders > minoder) && (orders <= maxorder);

		System.out.println(" If order got placed :" + placed);

	}

	void checkItems() {
		String productName = "EGGS";

		int price = 120;
		int moneyHave = 100;

		System.out.println((price > moneyHave) + " : check the Amooountuu :" + "to Buy " + productName);

	}

}
