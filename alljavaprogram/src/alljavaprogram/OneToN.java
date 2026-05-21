package alljavaprogram;

import java.util.Scanner;

public class OneToN {

    public static void main(String[] args) {

        int n;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        n = sc.nextInt();

        // Print numbers from 1 to n using for loop
        for (int i = 1; i <= n; i++) {

            System.out.println(i);
        }

        sc.close();
    }
}