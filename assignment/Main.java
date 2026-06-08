package assignment;
import java.util.Scanner;
public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        Employee e = new Employee();

        System.out.print("Employee ID : ");
        e.id = sc.nextInt();
        sc.nextLine();

        System.out.print("Employee Name : ");
        e.name = sc.nextLine();

        System.out.println("Monthly Salaries:");

        for (int i = 0; i < 3; i++) {
            e.sal[i] = sc.nextDouble();
        }

        e.show();
    }}