# ADSA Lab Cycle — Data Structures and Algorithms in Java

A set of standalone Java lab programs demonstrating core data structures, sorting techniques, tree operations, and recursive backtracking. Each program has its own `main` method and can be run independently. The source files remain at the repository root to keep lab exercises easy to locate.

## Repository contents

| Source file | What it demonstrates | Main operations |
| --- | --- | --- |
| `AVLTree.java` | Self-balancing binary search tree | Insert, search, inorder, preorder, postorder |
| `HeapMaxDemo.java` | Array-backed max heap | Insert, remove maximum, display |
| `HeapMinDemo.java` | Array-backed min heap | Insert, remove minimum, display |
| `MergeSortDemo.java` | Divide-and-conquer sorting | Read an array, split, merge, print sorted values |
| `QuickSortDemo.java` | In-place partition-based sorting | Read an array, partition around a pivot, sort recursively |
| `NQueens.java` | Constraint-based backtracking | Place N queens without column or diagonal conflicts |

## Requirements

- Java Development Kit (JDK) 17 or later.
- `java` and `javac` available on the terminal `PATH`.

Verify the setup:

```bash
java -version
javac -version
```

## Compile all programs

Run these commands from the repository root:

```bash
mkdir -p out
javac -d out *.java
```

The heap implementation classes are nested inside their respective demo classes, avoiding duplicate top-level class names when all source files are compiled together.

## Run a program

```bash
java -cp out MergeSortDemo
java -cp out QuickSortDemo
java -cp out AVLTree
java -cp out HeapMaxDemo
java -cp out HeapMinDemo
java -cp out NQueens
```

The sorting programs and N-Queens program request terminal input. The AVL tree presents a menu. The heap programs run fixed demonstration values.

### Example: Merge Sort

```text
Enter the number of elements: 5
Enter 5 integer value(s):
9 2 7 1 4
Sorted array:
1 2 4 7 9
```

### Example: N-Queens

For `N = 4`, the program prints the two valid board arrangements and reports `Total solutions: 2`.

## How the programs work

- **AVL tree:** inserts values into a binary search tree, updates node heights, calculates balance factors, and applies single or double rotations.
- **Heaps:** store complete binary trees in arrays. Parent/child index calculations maintain max-heap or min-heap ordering after insertion and removal.
- **Merge sort:** recursively divides the input and merges sorted halves. It is stable because equal values from the left half are selected first.
- **Quick sort:** partitions the array around a pivot and recursively sorts the partitions. Average time is `O(n log n)`; worst-case time is `O(n²)`.
- **N-Queens:** uses backtracking and column/diagonal occupancy arrays to reject unsafe placements before exploring the next row.

## Complexity summary

| Algorithm / operation | Typical time complexity | Extra space |
| --- | --- | --- |
| AVL tree search / insertion | `O(log n)` | `O(log n)` insertion recursion |
| Heap insertion / removal | `O(log n)` | `O(1)` auxiliary |
| Merge sort | `O(n log n)` | `O(n)` |
| Quick sort | Average `O(n log n)`, worst `O(n²)` | Average `O(log n)` recursion; worst `O(n)` |
| N-Queens | Exponential search; candidate arrangements grow factorially | `O(N)` state, excluding printed boards and recursion |

## Project structure

```text
ADSAALabcycle/
├── AVLTree.java
├── HeapMaxDemo.java
├── HeapMinDemo.java
├── MergeSortDemo.java
├── NQueens.java
├── QuickSortDemo.java
├── docs/
│   └── PROJECT_AND_INTERVIEW_GUIDE.md
├── .gitignore
└── README.md
```

## Learning and interview preparation

See [`docs/PROJECT_AND_INTERVIEW_GUIDE.md`](docs/PROJECT_AND_INTERVIEW_GUIDE.md) for plain-language explanations, execution flow, complexity discussion, likely interview questions, and a project walkthrough to practise.

## Scope

This repository is a learning and lab-practice collection, not a packaged production application or a reusable Java library. The examples focus on algorithm clarity. A useful next step is adding automated tests for edge cases and performance measurements.
