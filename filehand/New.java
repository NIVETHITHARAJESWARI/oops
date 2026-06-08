package filehand;

import java.io.*;

public class New {

    public static void main(String[] args) throws IOException {

        File f = new File(
            "C:\\Users\\nivet\\eclipse-workspace\\oops\\src\\filehand\\data.txt"
        );

        if (f.createNewFile()) {
            System.out.println("File created");
        } else {
            System.out.println("File already exists");
            System.out.println(f.getAbsolutePath());
            System.out.println(f.getName());
        }

        System.out.println("Exists: " + f.exists());
    }
}