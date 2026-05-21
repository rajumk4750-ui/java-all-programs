package alljavaprogram;

import java.util.Scanner;

public class SumOfN {

    public static void main(String[] args) {

        int n, i = 1, sum = 0;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        n = sc.nextInt();

        // Sum of n numbers using do while loop
        do {

            sum = sum + i;
            i++;

        } while (i <= n);

        System.out.println("Sum = " + sum);

        sc.close();
    }
}