import java.util.Scanner;

public class IT25102067Lab8Q1A {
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

        // Print the array in reverse order
        System.out.println();
        System.out.println("Array in Reverse Order:");

        for (int i = myArray.length - 1; i >= 0; i--) {
            System.out.print(myArray[i] + " ");
        }
    }
}