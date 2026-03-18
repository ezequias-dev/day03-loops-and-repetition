public class Main {

    public static void main(String[] args) {

        // for
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
        }

        System.out.println();

        // while
        int count = 1;

        while (count <= 5) {
            System.out.println("Count: " + count);
            count++;
        }

        System.out.println();

        // acumulador
        int sum = 0;

        for (int i = 1; i <= 5; i++) {
            sum = sum + i;
        }

        System.out.println("Final sum: " + sum);
    }
}