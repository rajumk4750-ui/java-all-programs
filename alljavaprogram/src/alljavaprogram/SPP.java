package alljavaprogram;

class TextManipulator {

    String text;

    // Constructor
    TextManipulator(String text1) {

        text = text1;
    }

    // Method to get text
    String getText() {

        return text;
    }

    // Method to append text
    void textAppend(String newText) {

        text = text.concat(newText);
    }
}

class Printer {

    void disp(TextManipulator tm) {

        String t;

        t = tm.getText();

        System.out.println(t);
    }
}

public class SPP {

    public static void main(String[] args) {

        TextManipulator tm = new TextManipulator("GPT ");

        Printer p = new Printer();

        p.disp(tm);

        tm.textAppend("Polytechnic ");
        tm.textAppend("Vijayapur");

        p.disp(tm);
    }
}