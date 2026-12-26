//Method that returns a value
//Use int instead of void when the method gives back a number.

class Addtion {

public static void main(String args[]) {

int total = Calculator.add( 10,20);
System.out.println("Total:" + total);
}
}
class Calculator {
public static int add( int a, int b) {
return a + b;
}
}
