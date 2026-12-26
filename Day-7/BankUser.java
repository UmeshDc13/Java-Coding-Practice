class BankUser
 {

 String name          = "Umesh";
 byte   age           = 23;            //-127 to 128
 long   accNumb       = 290122648502l; // -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
 int    accBalance    = 2000000;       //-2,147,483,648 to 2,147,483,647
 short  fundTransfer  = 3500;          //-32,768 to 32,767
 boolean isaccBalace  = accBalance >= 3000000; //false
 
 public static void main (String args []) {
 
  System.out.println("Main() starts");
  
  BankUser bankUser = new BankUser();// creating a object of BankUser class
  
  bankUser.printAccountDetails();// calling statement from printAccountDetails() Method;
  
  System.out.println("Main() ENDs");
 
 }
 private void printAccountDetails() {
 
 System.out.println("Name            :" + name);
 System.out.println("Age             :"  + age);
 System.out.println("Account Number  :" + accNumb);
 System.out.println("Account Balance :" + accBalance);
 System.out.println("Fund Transfer   :" + fundTransfer);
 System.out.println("Print Boolean   :" + isaccBalace);
 
 
 }
 
 }
 