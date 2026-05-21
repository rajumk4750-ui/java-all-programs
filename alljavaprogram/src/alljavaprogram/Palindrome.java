package alljavaprogram;
import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {

        int n, temp, sum = 0, r;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number to check for palindrome: ");
        n = sc.nextInt();

        temp = n;

        while (n > 0) {

            r = n % 10;
            sum = (sum * 10) + r;
            n = n / 10;
        }

        if (temp == sum) {

            System.out.println("Given number is palindrome");
        }
        else {

            System.out.println("Given number is not palindrome");
        }

        sc.close();
    }
}