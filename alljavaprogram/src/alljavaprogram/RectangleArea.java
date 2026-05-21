package alljavaprogram;

import java.util.Scanner;

public class RectangleArea {

    public static void main(String[] args) {

        int length, breadth, area;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        length = sc.nextInt();

        System.out.print("Enter breadth: ");
        breadth = sc.nextInt();

        // Calculate area of rectangle
        area = length * breadth;

        System.out.println("Area of Rectangle = " + area);

        sc.close();
    }
}