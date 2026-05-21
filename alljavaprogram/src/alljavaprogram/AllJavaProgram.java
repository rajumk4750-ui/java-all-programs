//this variable 

package alljavaprogram;


class ThisVariable {

    private String name;
    private int age;

    // Constructor using this keyword
    ThisVariable(String name, int age) {

        this.name = name;
        this.age = age;
    }

    // Display Method
    public void display() {

        System.out.println("Name = " + name);
        System.out.println("Age = " + age);
    }
}

public class AllJavaProgram {

    public static void main(String[] args) {

        ThisVariable s1 = new ThisVariable("Ram", 20);

        s1.display();
    }
}