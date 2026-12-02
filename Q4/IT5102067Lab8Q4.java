import java.util.Scanner;

public class IT5102067Lab8Q4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create array 
        int[] studentsArray = new int[8];

      
        for (int i = 0; i < studentsArray.length; i++) {

            while (true) {

                System.out.print("Enter Student ID for Student "
                        + (i + 1) + ": ");

                int studentID = input.nextInt();

                // Check the ID is positive
                if (studentID > 0) {

                    // Store the valid Student ID
                    studentsArray[i] = studentID;
                    break;

                } else {

                    // Display error message
                    System.out.println(
                        "Error: Please Enter ONLY Positive Numbers"
                    );
                }
            }
        }

        // Ask for the Student ID to search
        System.out.print("\nEnter a Student ID to Search: ");
        int searchID = input.nextInt();

        // Check the ID is found
        boolean found = false;

        for (int i = 0; i < studentsArray.length; i++) {

            if (studentsArray[i] == searchID) {
                found = true;
                break;
            }
        }

        // Display result
        if (found) {
            System.out.println("Student is Available");
        } else {
            System.out.println("Student is Not Available");
        }
    }
}