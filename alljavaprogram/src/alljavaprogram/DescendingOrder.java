package alljavaprogram;

import java.util.Arrays;

public class DescendingOrder {

    public static void main(String[] args) {

        int[] arr = {5, 2, 9, 1, 7};

        // Sort array in ascending order first
        Arrays.sort(arr);

        System.out.println("Descending Order:");

        // Print array in reverse order
        for (int i = arr.length - 1; i >= 0; i--) {

            System.out.print(arr[i] + " ");
        }
    }
}