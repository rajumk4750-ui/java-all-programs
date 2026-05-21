package alljavaprogram;

import java.io.*;

public class TestThrows {

    public static void readFile() throws IOException {

        FileReader file = new FileReader("src/alljavaprogram/Test.java");
    }

    public static void main(String[] args) {

        try {

            readFile();

            System.out.println("File found");
        }

        catch (IOException e) {

            System.out.println("File not found");
        }
    }
}