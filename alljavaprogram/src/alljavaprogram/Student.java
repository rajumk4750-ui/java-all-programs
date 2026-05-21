

// parameter and constructor


package alljavaprogram;

class Student {

    int id;
    String name;

    // Default Constructor
    Student() {
        id = 101;
        name = "Raju";
    }

    // Copy Constructor
    Student(Student s) {
        id = s.id;
        name = s.name;
    }

    // Method to display values
    void display() {
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
    }

    public static void main(String[] args) {

        // Calling Default Constructor
        Student s1 = new Student();

        // Calling Copy Constructor
        Student s2 = new Student(s1);

        System.out.println("Default Constructor Values:");
        s1.display();

        System.out.println("\nCopy Constructor Values:");
        s2.display();
    }
}