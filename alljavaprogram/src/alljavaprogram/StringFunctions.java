package alljavaprogram;

public class StringFunctions {

    public static void main(String[] args) {

        String str = "Hello Java";

        // String inbuilt functions
        System.out.println("Original String : " + str);

        System.out.println("Length : " + str.length());

        System.out.println("Upper Case : " + str.toUpperCase());

        System.out.println("Lower Case : " + str.toLowerCase());

        System.out.println("Character at index 1 : " + str.charAt(1));

        System.out.println("Substring : " + str.substring(0, 5));

        System.out.println("Replace : " + str.replace('a', '@'));

        System.out.println("Contains Java : " + str.contains("Java"));
    }
}