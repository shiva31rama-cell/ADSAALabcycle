import java.util.Scanner;

/** Sorts user-provided integers using in-place quick sort. */
public class QuickSortDemo {
    public static void quickSort(int[] values, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(values, low, high);
        quickSort(values, low, pivotIndex - 1);
        quickSort(values, pivotIndex + 1, high);
    }

    private static int partition(int[] values, int low, int high) {
        int pivot = values[high];
        int smallerOrEqual = low - 1;
        for (int current = low; current < high; current++) {
            if (values[current] <= pivot) {
                smallerOrEqual++;
                swap(values, smallerOrEqual, current);
            }
        }
        swap(values, smallerOrEqual + 1, high);
        return smallerOrEqual + 1;
    }

    private static void swap(int[] values, int first, int second) {
        int temporary = values[first];
        values[first] = values[second];
        values[second] = temporary;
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

            System.out.print("Before sorting: ");
            printArray(values);
            quickSort(values, 0, values.length - 1);
            System.out.print("After sorting:  ");
            printArray(values);
        }
    }

    private static void printArray(int[] values) {
        for (int i = 0; i < values.length; i++) {
            System.out.print(values[i] + (i + 1 == values.length ? "" : " "));
        }
        System.out.println();
    }
}
