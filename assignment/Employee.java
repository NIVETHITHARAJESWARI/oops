package assignment;

import java.util.Scanner;

public class Employee {
    int id;
    String name;
    double sal[] = new double[3];

    double totalSal() {
        double sum = 0;

        for (int i = 0; i < 3; i++) {
            sum += sal[i];
        }

        return sum;
    }

    double avgSal() {
        return totalSal() / 3;
    }

    int vowelCount() {
        int c = 0;

        for (int i = 0; i < name.length(); i++) {
            char ch = Character.toLowerCase(name.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                c++;
            }
        }

        return c;
    }

    String revName() {
        String r = "";

        for (int i = name.length() - 1; i >= 0; i--) {
            r = r + name.charAt(i);
        }

        return r;
    }

    void show() {
        System.out.println("\nEmployee ID : " + id);
        System.out.println("Employee Name : " + name);

        System.out.println("\nTotal Salary : " + (int)totalSal());
        System.out.println("Average Salary : " + (int)avgSal());

        System.out.println("\nNumber of Vowels : " + vowelCount());

        System.out.println("\nReversed Name : " + revName());
    }
}


