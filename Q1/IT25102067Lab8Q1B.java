import java.util.Scanner;

public class IT25102067Lab8Q1B {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create array 
        int[] myArray = new int[5];
		
		System.out.println("Enter 5 Numbers: ");

        // Get 5 numbers from the user
        for (int i = 0; i < myArray.length; i++) {
            System.out.print("Enter Number " + (i + 1) + ": ");
            myArray[i] = input.nextInt();
        }

        // Create even array 
        int[] evenArray = new int[5];

       
        int evenCount = 0;

        for (int i = 0; i < myArray.length; i++) {

            // Check the number is even
            if (myArray[i] % 2 == 0) {
                evenArray[evenCount] = myArray[i];
                evenCount++;
            }
        }

        // Display myArray
        System.out.println();
        System.out.println("myArray Contents:");

        for (int i = 0; i < myArray.length; i++) {
            System.out.print(myArray[i] + " ");
        }

        // Display evenArray
        System.out.println();
        System.out.println();
        System.out.println("evenArray Contents:");

        for (int i = 0; i < evenCount; i++) {
            System.out.print(evenArray[i] + " ");
        }
    }
}