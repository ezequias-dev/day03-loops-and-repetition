package day03.challenge;

import java.util.Scanner;

public class Day03Challenge {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many grades do you want to report? ");
        int quantity = scanner.nextInt();

        if (quantity < 1) {
            System.out.println("Invalid grades quantity.");
            scanner.close();
            return;
        }

        double sum = 0;

        for (int i = 1; i <= quantity; i++) {
            System.out.print("Enter grade " + i + ": ");
            sum += scanner.nextDouble();
        }

        double average = sum / quantity;
        String status;

        if (average >= 7) {
            status = "Approved";
        } else {
            status = "Failed";
        }

        System.out.println();
        System.out.printf("Final average: %.1f\n", average);
        System.out.println("Status: " + status);

        scanner.close();
    }
}