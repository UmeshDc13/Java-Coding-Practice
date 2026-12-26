class StudentAdmis {
public static void main (String args []) {
	
	String  studentName =  args[0];
	String  age         =  args[1];
	String  course      =  args[2];
    String  collegeName =  args[3];
	
	System.out.println("Student Name : " + studentName);
	System.out.println("Age          : " + age);
	System.out.println("course       :"  + course);
	System.out.println("collegeName  :"  + collegeName);
	
	admissionSuccess();
	
}
static void admissionSuccess(){
	System.out.println("admissionSuccess Successfull");
}
}
