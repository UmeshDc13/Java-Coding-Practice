import java.util.Scanner;
public class FundTransfer {

// Method to transfer funds betweeen accounts
public void transfer(String fromAccount, String ToAccount, double Amount) {
     
	 if(Amount > 0) {
	 System.out.println("Transferred INR " + Amount + " From " + fromAccount + " to " + ToAccount );
	 }
	 else {
	 System.out.println("Invalid Transfer Amount");
	 }
}
	 
	 public static void main(String[] args) {	 
	// FundTransfer transfer = new FundTransfer();
	 //Transfer funds from account 123456 to 987654 
	 //this is Direct out put 
	 //transfer.transfer("123456", "987654", 500.00);
	 
	 //Instead of hardcoding values in the code, how can I take input manually from the user and show the output
	 // user can gave output
	 Scanner sc = new Scanner(System.in);
	 
	 System.out.println("Enter From Account: ");
	 String fromAccount = sc.nextLine();
	 
	 System.out.println("Enter to Account: ");
	 String ToAccount = sc.nextLine();
	 
	 System.out.println("Enter Amount: ");
	 double Amount = sc.nextDouble();
	 
	 FundTransfer ft = new FundTransfer();
	 ft.transfer(fromAccount, ToAccount, Amount);
	 
	 sc.close();
	 
	 }
}


