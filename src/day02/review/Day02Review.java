package day02.review;

import java.util.Scanner;

public class Day02Review {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        System.out.print("Did you finish high school? (true/false): ");
        boolean completedHighSchool = input.nextBoolean();

        System.out.println();

        if (age < 0 || age > 130) {
            System.out.println("Invalid age.");
        } else if (age >= 18 && completedHighSchool) {
            System.out.println("Eligible for the position");
        } else {
            System.out.println("Not eligible for the position");
        }

        input.close();
    }
}