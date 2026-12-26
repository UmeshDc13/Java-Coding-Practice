//Write a program to display employee details provided through command-line 
//arguments, ensuring adherence to java naming convention

// public class Employeedetails {
// public static void main (String[] args) {
  //  String EmpName = args[0];
	//String EmpID = args[1];
	//String Dept = args[2];
	//String Salary = args[3];
	//System.out.println("EmployeeNAme:" + EmpName);
	//System.out.println("EmployeeID:" + EmpID);
	//System.out.println("Department:" + Dept);
	//System.out.println("Salary:" + Salary);
	//}
 // }	
 
 //Write a program demonstrating the use of various conventions and
// rules for naming identifers

public class Employeedetails {
	
	// constant (UPPER_CASE)
	static final double PI_VALUE = 3.14159;
	
	// Instance variable (camelCase)
	int employeeId = 101;
	
	// <Method name(camelCase)
	void displayDetails() {
		
		// Local variable (camelCase)
		String employeeName = "UMESH";
		
		System.out.println("EmployeeID :" + employeeId);
		System.out.println("EmployeeNAme :" + employeeName);
		System.out.println("PI Value :" + PI_VALUE);
	}
	
	public static void main(String[] args) {
		
		//object name (camelCase)
		Employeedetails demo = new Employeedetails();
		
	    demo.displayDetails();
	}
}

	