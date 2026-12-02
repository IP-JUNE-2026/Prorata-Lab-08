public class IT25102067Lab8Q2 {
    public static void main(String[] args) {

        // Create array A
        int[] A = {10, 20, 30, 40, 50};

        // Create array B
        int[] B = {34, 67, 12, 89, 12};

        // Create array C to store A + B
        int[] C = new int[5];

        
        for (int i = 0; i < C.length; i++) {
            C[i] = A[i] + B[i];
        }

        // Display array A
        System.out.println("A Array Contents:");

        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + " ");
        }

        // Display array B
        System.out.println();
        System.out.println();
        System.out.println("B Array Contents:");

        for (int i = 0; i < B.length; i++) {
            System.out.print(B[i] + " ");
        }

        // Display array C
        System.out.println();
        System.out.println();
        System.out.println("C Array Contents (A + B):");

        for (int i = 0; i < C.length; i++) {
            System.out.print(C[i] + " ");
        }
    }
}