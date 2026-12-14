import java.util.Scanner;

public class it26201329Lab8Q3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[6];
        int i = 0;

        while (i < 6) {
            System.out.print(
                "Enter a Positive Number (" + (i + 1) + "/6): "
            );

            int number = input.nextInt();

            if (number <= 0) {
                System.out.println(
                    "Error: Please Enter ONLY Positive Numbers"
                );
            } else {
                numbers[i] = number;
                i++;
            }
        }

        int maximum = numbers[0];

        System.out.println("\nArray Contents:");

        for (int j = 0; j < numbers.length; j++) {
            System.out.print(numbers[j] + " ");

            if (numbers[j] > maximum) {
                maximum = numbers[j];
            }
        }

        System.out.println(
            "\nThe Maximum Number Entered: " + maximum
        );

        input.close();
    }
}