package exercises;

import java.util.Scanner;

public class Exercise05 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int tableNumber = scanner.nextInt();

        System.out.println();

        for (int i = 1; i <= 10; i++) {
            int result = tableNumber * i;
            System.out.println(tableNumber + " x " + i + " = " + result);
        }

        scanner.close();
    }
}