public class PrimitiveDataTypes {

    byte byteValue;
    boolean booleanValue;
    char charValue;
    double doubleValue;
    float floatValue;
    int intValue;
    long longValue;
    short shortValue;

    public static void main(String[] args) {

        PrimitiveDataTypes p = new PrimitiveDataTypes();

        System.out.println("=== Default Values ===");
        System.out.println("byte    : " + p.byteValue);
        System.out.println("boolean : " + p.booleanValue);
        System.out.println("char    : [" + p.charValue + "]");
        System.out.println("double  : " + p.doubleValue);
        System.out.println("float   : " + p.floatValue);
        System.out.println("int     : " + p.intValue);
        System.out.println("long    : " + p.longValue);
        System.out.println("short   : " + p.shortValue);

        System.out.println("\n=== Size and Range ===");

        System.out.println("byte : " + Byte.SIZE +
                " bits, Range = " + Byte.MIN_VALUE +
                " to " + Byte.MAX_VALUE);

        System.out.println("short : " + Short.SIZE +
                " bits, Range = " + Short.MIN_VALUE +
                " to " + Short.MAX_VALUE);

        System.out.println("int : " + Integer.SIZE +
                " bits, Range = " + Integer.MIN_VALUE +
                " to " + Integer.MAX_VALUE);

        System.out.println("long : " + Long.SIZE +
                " bits, Range = " + Long.MIN_VALUE +
                " to " + Long.MAX_VALUE);

        System.out.println("float : " + Float.SIZE +
                " bits, Range = " + Float.MIN_VALUE +
                " to " + Float.MAX_VALUE);

        System.out.println("double : " + Double.SIZE +
                " bits, Range = " + Double.MIN_VALUE +
                " to " + Double.MAX_VALUE);

        System.out.println("char : " + Character.SIZE +
                " bits, Range = " + (int) Character.MIN_VALUE +
                " to " + (int) Character.MAX_VALUE);

        System.out.println("boolean : true / false");
    }
}