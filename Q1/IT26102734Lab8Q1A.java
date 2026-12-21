import java.util.Scanner;

public class IT26102734Lab8Q1A {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        System.out.println("Reverse order:");
        for (int i = 4; i >= 0; i--) {
            System.out.println(numbers[i]);
        }
    }
}
