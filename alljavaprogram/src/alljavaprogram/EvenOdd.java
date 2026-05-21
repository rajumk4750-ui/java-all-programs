package alljavaprogram;

import java.util.Scanner;

public class EvenOdd {

    public static void main(String[] args) {

        int num;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        // Check even or odd using if else
        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }

        sc.close();
    }
}