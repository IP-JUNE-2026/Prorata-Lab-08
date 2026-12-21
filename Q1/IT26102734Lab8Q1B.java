import java.util.Scanner;

public class IT26102734Lab8Q1B {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];
        int[] evenNumbers = new int[5];
        int count = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            if (numbers[i] % 2 == 0) {
                evenNumbers[count] = numbers[i];
                count++;
            }
        }

        System.out.println("Even numbers:");
        for (int i = 0; i < count; i++) {
            System.out.println(evenNumbers[i]);
        }
    }
}
