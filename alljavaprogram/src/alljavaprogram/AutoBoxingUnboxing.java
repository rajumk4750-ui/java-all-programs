package alljavaprogram;
public class AutoBoxingUnboxing {

    public static void main(String[] args) {

        // Primitive Data Types
        byte b = 10;
        short s = 20;

        // Autoboxing
        Byte byteObj = b;
        Short shortObj = s;

        System.out.println("Byte Object : " + byteObj);
        System.out.println("Short Object : " + shortObj);

        // Unboxing
        byte byteValue = byteObj;
        short shortValue = shortObj;

        System.out.println("Byte Value : " + byteValue);
        System.out.println("Short Value : " + shortValue);
    }
}