package com.kodewala.objectCreation.constructor;

public class AdmissionApp {
	
	private String firstName;
	private String lastName;
	private String from;
	private int age;
	private String course;
	private int courseFee;
	
	public AdmissionApp(String _firstName, String _lastName,String _from,
			int _age, String _course, int _courseFee) {
		
		this.firstName = _firstName;
		this.lastName = _lastName;
		this.from     = _from;
		this.age      = _age;
		this.course  = _course;
		this.courseFee = _courseFee;
		
	}

}
