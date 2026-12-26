class Account {
public static void main (String args[]) {

  String accountHolder = args[0];
  String accountNumber = args[1];
  String bankName      = args[2];
  String balance       = args[3];
  
  System.out.println("Account Holder Name: " + accountHolder);
  System.out.println("Account Number     : " + accountNumber);
  System.out.println("BankName           : " + bankName);
  System.out.println("Balance            : " + balance);
  
  accountCreated();
}
 static void accountCreated() {
	 System.out.println(" Bank Account Created Successfully!");
 }
 
}
