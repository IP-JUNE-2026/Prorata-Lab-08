import java.util.Scanner;

public class IT25102067Lab8Q3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create array 
        int[] numbers = new int[6];

       
        for (int i = 0; i < numbers.length; i++) {

           
            while (true) {

                System.out.print("Enter a Positive Number (" 
                        + (i + 1) + "/6): ");

                int number = input.nextInt();

                // Check the number is positive
                if (number > 0) {

                   
                    numbers[i] = number;
                    break;

                } else {

                    // Display error for zero or negative numbers
                    System.out.println(
                        "Error: Please Enter ONLY Positive Numbers"
                    );
                }
            }
        }

        // Display the array contents
        System.out.println();
        System.out.println("Array Contents:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        // Assume the first number is the maximum
        int maximum = numbers[0];

        // Find the maximum number
        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > maximum) {
                maximum = numbers[i];
            }
        }

        // Display the maximum number
        System.out.println();
        System.out.println("The Maximum Number Entered: " + maximum);
    }
}