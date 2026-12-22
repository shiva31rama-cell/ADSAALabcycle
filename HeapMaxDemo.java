import java.util.NoSuchElementException;

/** Demonstrates insertion and deletion in an array-backed max heap. */
public class HeapMaxDemo {
    private static final class MaxHeap {
        private final int[] values;
        private int size;

        private MaxHeap(int capacity) {
            if (capacity < 1) {
                throw new IllegalArgumentException("Heap capacity must be positive.");
            }
            values = new int[capacity];
        }

        private void insert(int value) {
            if (size == values.length) {
                throw new IllegalStateException("Heap is full.");
            }
            int index = size++;
            while (index > 0) {
                int parent = (index - 1) / 2;
                if (values[parent] >= value) {
                    break;
                }
                values[index] = values[parent];
                index = parent;
            }
            values[index] = value;
        }

        private int removeMax() {
            if (size == 0) {
                throw new NoSuchElementException("Heap is empty.");
            }
            int maximum = values[0];
            int last = values[--size];
            if (size > 0) {
                siftDown(0, last);
            }
            return maximum;
        }

        private void siftDown(int index, int value) {
            while (2 * index + 1 < size) {
                int child = 2 * index + 1;
                if (child + 1 < size && values[child + 1] > values[child]) {
                    child++;
                }
                if (value >= values[child]) {
                    break;
                }
                values[index] = values[child];
                index = child;
            }
            values[index] = value;
        }

        private void display() {
            for (int i = 0; i < size; i++) {
                System.out.print(values[i] + (i + 1 == size ? "" : " "));
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MaxHeap heap = new MaxHeap(6);
        int[] input = {40, 80, 35, 90, 45, 50};
        for (int value : input) {
            heap.insert(value);
            heap.display();
        }
        System.out.println("Deleted maximum: " + heap.removeMax());
        heap.display();
    }
}
