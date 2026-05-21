package alljavaprogram;

public class Primitive_nonprimitive{
	public static void main(String[] args) {

        // Primitive Data Types
        byte b = 10;
        short s = 100;
        int i = 1000;
        long l = 100000L;

        float f = 12.3f;
        double d = 9.91;

        char c = 'A';
        boolean flag = true;

        // Non-Primitive Data Types
        String message = "Hello Java";

        int numbers[] = {10, 20, 30, 40, 500};

        // Printing Primitive Data Types
        System.out.println("Byte : " + b);
        System.out.println("Short : " + s);
        System.out.println("Int : " + i);
        System.out.println("Long : " + l);

        System.out.println("Float : " + f);
        System.out.println("Double : " + d);

        System.out.println("Char : " + c);
        System.out.println("Boolean : " + flag);

        // Printing Non-Primitive Data Types
        System.out.println("String : " + message);

        System.out.println("Array Elements : ");

        for (int n : numbers) {
            System.out.println(n);
        }
    }
}