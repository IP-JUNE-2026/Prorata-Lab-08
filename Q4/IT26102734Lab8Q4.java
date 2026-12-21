import java.util.Scanner;

public class IT26102734Lab8Q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] studentIDs = new String[8];

        for (int i = 0; i < 8; i++) {
            System.out.print("Enter Student ID " + (i + 1) + ": ");
            studentIDs[i] = input.next();
        }

        System.out.print("Enter Student ID to search: ");
        String searchID = input.next();

        boolean found = false;
        for (int i = 0; i < 8; i++) {
            if (studentIDs[i].equals(searchID)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Student is Available");
        } else {
            System.out.println("Student is Not Available");
        }
    }
}
