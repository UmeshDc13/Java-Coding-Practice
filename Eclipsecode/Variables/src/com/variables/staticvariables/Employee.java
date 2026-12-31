package com.variables.staticvariables;

public class Employee {
	
	String name;
	int age;
	static int namesCount= 0;
	
	public Employee(String _name, int _age) {
		this.name = _name;
		this.age = _age;
		namesCount++;
	}
//	public Employee() {
//		namesCount++;
//	}
	 static void namesCount1() {
			System.out.println("Total Count :" + namesCount );
			
		}
	
	public static void main(String[] args) {
		Employee emp1 = new Employee("Umesh", 23);
		Employee emp2 = new Employee("Raju", 30);
		Employee emp3 = new Employee(null, namesCount);
		
		System.out.println(emp1.name + emp1.age);
		System.out.println(emp2.name + emp2.age);
		
		Employee.namesCount1();
		
	}
}
	
