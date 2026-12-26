class PersonalInfo {
	
	////Method that returns a value
//Use int instead of void when the method gives back a number

public static int CalculateBirthyear(int age){
return 2026-age;
}
}

class Birthyear {
public static void main (String args []) {
  int birthyear = PersonalInfo.CalculateBirthyear(20);
  
  System.out.println("MY NAME IS UMESH DC");
  System.out.println("I AM FROM KOLAR");
  System.out.println("I was Born In the "+ birthyear);
	}
	}
	
  
