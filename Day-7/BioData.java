class PersonalDetails 

{

  String name     = "Umesh D C";
  byte    age     = 23;
  short birthYear = 2002;
  int  salary     = 120000;
  long population = 9380376619l;
  char grade      = 'A';
  boolean isCorrectAge = true;
  
  
  public static void main (String args [])
  {
     // creating an  object from PersonalDetails class  
	PersonalDetails details = new PersonalDetails();
	
    // calling statement // calling bioData() Method ;
    details.bioData();	
  
  
  }
  
  private void bioData() {
  
    System.out.println("Person Name :" + name);
    System.out.println("Age         :" + age);
    System.out.println("YearOfBirth :" + birthYear);
    System.out.println("Salary      :" + salary);
    System.out.println("Population  :" + population);
    System.out.println("Grade       :" + grade);
    System.out.println("Bollean     :" + isCorrectAge);
    System.out.println("");
	
    
  }
  
  
}