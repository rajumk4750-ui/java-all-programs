package alljavaprogram;

class Student1 {

    private String name;

    // Constructor
    Student1(String name) {

        this.name = name;
    }

    // Responsibility 1: Get Student Name
    public String getName() {

        return name;
    }
}

class Student1Printer {

    // Responsibility 2: Print Student Details
    public void print(Student1 s) {

        System.out.println("Student Name: " + s.getName());
    }
}

public class SRP {

    public static void main(String[] args) {

        Student1 s1 = new Student1("Ram");

        Student1Printer sp = new Student1Printer();

        sp.print(s1);
    }
}