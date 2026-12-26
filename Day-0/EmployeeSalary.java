// write a program to explore the primitive data types and print the 
//employee's salary details if permitted(use boolean)

public class EmployeeSalary {

    public static void main(String[] args) {

        // Primitive Data Types
        int employeeId = 101;
        double salary = 55000.50;
        char grade = 'A';
        boolean isPermitted = true;

        System.out.println("Employee ID : " + employeeId);
        System.out.println("Grade       : " + grade);

        // Using boolean
        if (isPermitted) {
            System.out.println("Salary      : " + salary);
        } else {
            System.out.println("Salary details are not permitted.");
        }
    }
}