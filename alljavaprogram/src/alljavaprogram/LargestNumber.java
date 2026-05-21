package alljavaprogram;

import java.util.Scanner;

public class LargestNumber {

    public static void main(String[] args) {

        int a, b, c;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        System.out.print("Enter third number: ");
        c = sc.nextInt();

        // Finding largest number using if else
        if (a > b && a > c) {
            System.out.println(a + " is the largest number");
        } 
        else if (b > a && b > c) {
            System.out.println(b + " is the largest number");
        } 
        else {
            System.out.println(c + " is the largest number");
        }

        sc.close();
    }
}