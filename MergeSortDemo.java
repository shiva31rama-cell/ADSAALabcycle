import java.util.Scanner;

/** Sorts user-provided integers using the stable merge sort algorithm. */
public class MergeSortDemo {
    public static void mergeSort(int[] values, int left, int right) {
        if (left >= right) {
            return;
        }
        int middle = left + (right - left) / 2;
        mergeSort(values, left, middle);
        mergeSort(values, middle + 1, right);
        merge(values, left, middle, right);
    }

    private static void merge(int[] values, int left, int middle, int right) {
        int[] leftPart = new int[middle - left + 1];
        int[] rightPart = new int[right - middle];
        System.arraycopy(values, left, leftPart, 0, leftPart.length);
        System.arraycopy(values, middle + 1, rightPart, 0, rightPart.length);

        int i = 0;
        int j = 0;
        int destination = left;
        while (i < leftPart.length && j < rightPart.length) {
            if (leftPart[i] <= rightPart[j]) {
                values[destination++] = leftPart[i++];
            } else {
                values[destination++] = rightPart[j++];
            }
        }
        while (i < leftPart.length) {
            values[destination++] = leftPart[i++];
        }
        while (j < rightPart.length) {
            values[destination++] = rightPart[j++];
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the number of elements: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid integer size.");
                return;
            }
            int size = scanner.nextInt();
            if (size < 0) {
                System.out.println("Array size cannot be negative.");
                return;
            }

            int[] values = new int[size];
            System.out.println("Enter " + size + " integer value(s):");
            for (int i = 0; i < size; i++) {
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input at position " + (i + 1) + ".");
                    return;
                }
                values[i] = scanner.nextInt();
            }

            mergeSort(values, 0, values.length - 1);
            System.out.println("Sorted array:");
            for (int i = 0; i < values.length; i++) {
                System.out.print(values[i] + (i + 1 == values.length ? "" : " "));
            }
            System.out.println();
        }
    }
}
