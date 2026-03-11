import java.util.*;
public class NQueens {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        // We want to place n queens on a n x n chessboard
        System.out.println("Enter the chess board SIZE:");
        int n = sc.nextInt();

        // array stores the column position of queens
        // Ex: x[2] = 3 means queen in row 2 is placed in column 3
        int[] x = new int[n + 1];

        // Start placing queens from row 1
        nQueens(1, n, x);
    }

    //  function tries to place queens row by row
    static void nQueens(int k, int n, int[] x) {

        // Try placing the queen in every column of row k
        for (int i = 1; i <= n; i++) {

            // Check if placing queen at (row k, column i) is safe
            if (place(k, i, x)) {

                // If safe, place the queen
                x[k] = i;

                // If this is the last row, we found a complete solution
                if (k == n) {
                    printSolution(x, n);
                } 
                // Otherwise, move to the next row
                else {
                    nQueens(k + 1, n, x);
                }
            }
        }
    }

    // This function checks if a queen can be placed safely
    static boolean place(int k, int i, int[] x) {

        // Check with all previously placed queens
        for (int j = 1; j < k; j++) {

            // Condition 1: Same column (not allowed)
            // Condition 2: Same diagonal (not allowed)
            if (x[j] == i || Math.abs(x[j] - i) == Math.abs(j - k)) {
                return false;x[j] 
            }
        }

        // If no conflicts, the position is safe
        return true;
    }

    // This function prints the chessboard solution
    static void printSolution(int[] x, int n) {

        System.out.println("Solution:");

        for (int i = 1; i <= n; i++) {          // For each row
            for (int j = 1; j <= n; j++) {      // For each column

                // If column matches queen position, print Q
                if (x[i] == j) {
                    System.out.print("Q ");
                } 
                // Otherwise print empty space
                else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}
