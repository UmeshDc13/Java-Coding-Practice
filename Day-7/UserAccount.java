class UserAccount 
{

 byte failedLogins = 23;
 short sessionMinutes = 32767;
 int pageSize = 50000;
 long userId  = 93803766190L;
 boolean isActive = true;

public static void main (String args []) {

  System.out.println("main(StartS)");
  
  // Creating a object for UserAccount class;
  UserAccount userAccount = new UserAccount();
  
  // calling statement // calling printUserInfo() method;
  userAccount.printUserInfo();
  
  
  System.out.println("main(ENDS)");

}

private void printUserInfo() {
  
  System.out.println("Failed Logins :" + failedLogins);
  System.out.println("Session Minutes :" + sessionMinutes);
  System.out.println("Page Size :" + pageSize);
  System.out.println("User Id :" + userId);
  System.out.println("Boolean :" + isActive);
  

}



}