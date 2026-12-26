/**
 * @author umesh @version @since @category
 */

public class Person {

	/**
	 * 
	 * @param args
	 */
	public static void main(String[] args) {

		int userAge = Integer.parseInt(args[0]);

		int minAge = 18;
		int maxAge = 45;

		// condtion1 or condition2 should be true any one true condition True right!
		boolean result = userAge > minAge || userAge < maxAge;// 17True 17>18 /17<45

		// boolean result = userAge > minAge && userAge <maxAge;//17 false
		// condtion 1 and condition 2 Both should be True

		System.out.println("To Elgible to write Test :" + result);

	}
}
