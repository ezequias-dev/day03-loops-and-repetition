package exercises;

import java.util.Scanner;

public class Exercise06 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Type a message: ");
        String message = scanner.nextLine();

        System.out.print("How many times should it appear? ");
        int times = scanner.nextInt();

        System.out.println();

        if (times < 1) {
            System.out.println("Invalid number of times.");
        } else {
            for (int i = 1; i <= times; i++) {
                System.out.println(message);
            }
        }

        scanner.close();
    }
}