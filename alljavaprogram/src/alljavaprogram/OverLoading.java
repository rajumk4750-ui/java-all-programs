package alljavaprogram;

class Addition {

    // Method Overloading
    void add(int a, int b) {

        System.out.println("Sum of two numbers = " + (a + b));
    }

    void add(int a, int b, int c) {

        System.out.println("Sum of three numbers = " + (a + b + c));
    }
}

public class OverLoading {

    public static void main(String[] args) {

        Addition obj = new Addition();

        obj.add(10, 20);

        obj.add(10, 20, 30);
    }
}