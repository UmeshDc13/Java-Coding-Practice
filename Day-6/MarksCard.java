class SubjectDetails 
 {
 
 public static void main (String input[]) {
	 
	 String Subjects = input[0];
	 int kannada = Integer.parseInt(input[1]);
	 int english = Integer.parseInt(input[2]);
	 int hindi   = Integer.parseInt(input[3]);
	 int maths   = Integer.parseInt(input[4]);
	 int science = Integer.parseInt(input[5]);
	 int biology = Integer.parseInt(input[6]);
	 
	 int totalMarks = kannada + english + hindi + maths + science + biology ;
	 
	 // Cast totalMarks to (double) so Java keeps the decimal values during division
      
	 double percentage = ((double) totalMarks / 600) * 100;
	 
	 System.out.println("Enter the  Total Subject : " + Subjects );
	 System.out.println("Enter Kannada Marks      : " + kannada );
	 System.out.println("Enter English Marks      : " + english);
	 System.out.println("Enter Hindi   Marks      : " + hindi);
	 System.out.println("Enter Maths   Marks      : " + maths);
	 System.out.println("Enter Science Marks      : " + science);
	 System.out.println("Enter Biology Marks      : " + biology);
	 System.out.println("Total Marks of All Sub   : " + totalMarks);
	 System.out.println("Percentage               : " + percentage + " % ");
	 
	 
 
 
 }
 }