import java.util.Scanner;

/** Enumerates solutions to the N-Queens problem using backtracking. */
public class NQueens {
    private static int solutionCount;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the chessboard size (N): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid integer.");
                return;
            }
            int n = scanner.nextInt();
            if (n < 1) {
                System.out.println("N must be at least 1.");
                return;
            }

            int[] queenColumnByRow = new int[n];
            boolean[] usedColumns = new boolean[n];
            boolean[] usedDescendingDiagonals = new boolean[2 * n - 1];
            boolean[] usedAscendingDiagonals = new boolean[2 * n - 1];
            solutionCount = 0;

            placeQueens(0, n, queenColumnByRow, usedColumns,
                    usedDescendingDiagonals, usedAscendingDiagonals);
            System.out.println("Total solutions: " + solutionCount);
        }
    }

    private static void placeQueens(
            int row,
            int n,
            int[] queenColumnByRow,
            boolean[] usedColumns,
            boolean[] usedDescendingDiagonals,
            boolean[] usedAscendingDiagonals) {
        if (row == n) {
            solutionCount++;
            printBoard(queenColumnByRow, n, solutionCount);
            return;
        }

        for (int column = 0; column < n; column++) {
            int descendingDiagonal = row - column + n - 1;
            int ascendingDiagonal = row + column;
            if (usedColumns[column]
                    || usedDescendingDiagonals[descendingDiagonal]
                    || usedAscendingDiagonals[ascendingDiagonal]) {
                continue;
            }

            queenColumnByRow[row] = column;
            usedColumns[column] = true;
            usedDescendingDiagonals[descendingDiagonal] = true;
            usedAscendingDiagonals[ascendingDiagonal] = true;

            placeQueens(row + 1, n, queenColumnByRow, usedColumns,
                    usedDescendingDiagonals, usedAscendingDiagonals);

            usedColumns[column] = false;
            usedDescendingDiagonals[descendingDiagonal] = false;
            usedAscendingDiagonals[ascendingDiagonal] = false;
        }
    }

    private static void printBoard(int[] queenColumnByRow, int n, int number) {
        System.out.println("\nSolution " + number + ":");
        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) {
                System.out.print(queenColumnByRow[row] == column ? "Q " : ". ");
            }
            System.out.println();
        }
    }
}
