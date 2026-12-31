// 1. Package declaration: places this class inside the com.variables.staticvariables folder
package com.variables.staticvariables;

// 2. Class declaration: creates the StudentAddmi blueprint
public class StudentAddmi 
{
	// 3. Instance variables: each student object gets its own separate copy of these
	String name;
	int age;
	String from;
	
	// 4. Static variable: belongs to the class and is shared by every student object
	static String schoolName = "APSCE College Of Engineering";
	
	// 5. Static counter variable: starts at 0 and tracks how many students are created
	static int countStudent = 0;
	
	// 6. Parameterized constructor: runs automatically when `new StudentAddmi(...)` is called
	public StudentAddmi(String _name, int _age, String _from) 
	{
		// 7. Assign incoming parameter values to this specific object's instance variables
		this.name = _name;
		this.age = _age;
		this.from = _from;
		
		// 8. Increment the shared static counter by 1 for each new student created
		countStudent++;
	}
	
	// 9. Main method: entry point where Java starts running your program
	public static void main(String[] args)
	{
		// 10. Create first object: runs constructor with ("Umesh", 25, "Kolar") -> countStudent becomes 1
		StudentAddmi student1 = new StudentAddmi("Umesh", 25, "Kolar");
		
		// 11. Create second object: runs constructor with ("Prajwal", 26, "ilkall") -> countStudent becomes 2
		StudentAddmi student2 = new StudentAddmi("Prajwal", 26, "ilkall");
		
		// 12. Print the shared static college name using the class name
		System.out.println(StudentAddmi.schoolName);
		
		// 13. Print the total number of students created (prints 2)
		System.out.println("Total Students : " + countStudent);
		
		// 14. Print header and instance variables belonging to student1
		System.out.println("\nStudent 1 Details");
		System.out.println(" Name : " + student1.name + " \n Age : " + student1.age + "\n from : " + student1.from);
		
		// 15. Print header and instance variables belonging to student2
		System.out.println(" \nStudent 2 Details");
		System.out.println(" Name : " + student2.name + " \n Age : " + student2.age + "\n from : " + student2.from);
	}
}