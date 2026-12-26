class EmployeSalary 

 { 
 public static void main (String input[]) {
	 
	 String employeeName = input[0];
	 int basicPay        = Integer.parseInt(input[1]);
	 int houseAllowance  = Integer.parseInt(input[2]);
	 int trvaelAllowance = Integer.parseInt(input[3]);
	 int medicalBonus    = Integer.parseInt(input[4]);
	 int specialBonus    = Integer.parseInt(input[5]);
	 int overtimePay     = Integer.parseInt(input[6]);
	 
	 int grossSalary = basicPay + houseAllowance + trvaelAllowance + medicalBonus + specialBonus + overtimePay;
	 
	 double percenatgeExpensives  = ((double) grossSalary / 100000)*100;
	 
 
    System.out.println("Enter Employee Name : " + employeeName);
    System.out.println("Basic Pay           : " + basicPay);
    System.out.println("houseAllowance      : " + houseAllowance);
    System.out.println("trvaelAllowance     : " + trvaelAllowance);
    System.out.println("medicalBonus        : " + medicalBonus);
    System.out.println("specialBonus        : " + specialBonus);
    System.out.println("overtimePay         : " + overtimePay);
    System.out.println("Total Gross Salary  : " + grossSalary);
	System.out.println("percenatge of Expensivess : " + percenatgeExpensives + " % " );
	
 }
 
 }
