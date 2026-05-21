package alljavaprogram;

import java.util.Arrays;

public class AscendingDescending {

    public static void main(String[] args) {

        int[] arr = {5, 2, 9, 1, 7};

        // Sort array
        Arrays.sort(arr);

        // Ascending Order
        System.out.println("Ascending Order:");

        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i] + " ");
        }

        // Descending Order
        System.out.println("\nDescending Order:");

        for (int i = arr.length - 1; i >= 0; i--) {

            System.out.print(arr[i] + " ");
        }
    }
}