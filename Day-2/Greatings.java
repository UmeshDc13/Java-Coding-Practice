
// The file As saved As Greatings.java
//class Welcome {

// write a method which is to do th work / task
//  main class  is welcome
// with main method we can change or save with differnt file names 
 	
// public static void main(String[]args) {

//System.out.println("Welcome Every One ");// printing
//}
//}

class Welcome {
	// write a method which is to do th work / task
	public static void main(String args []){
		System.out.println("Welcome Everyone");
		
		// calling the Method
		// from another class file
		Schedule.DisplaySchedule();
	}
}

class Schedule {
	public static void DisplaySchedule(){
		System.out.println("Session timing @10AM/(Mon to fri)");
	}
}
