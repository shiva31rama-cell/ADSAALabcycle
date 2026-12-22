# ADSA Lab Cycle — Project and Interview Guide

## 1. Explain this repository simply

This repository contains small Java programs that show how common data structures and algorithms work. It is useful for practising programming fundamentals, understanding time complexity, and preparing to explain algorithm choices in a technical interview or lab viva.

It is not one integrated application: each `.java` file is a separate console program.

A concise introduction you can practise:

> “I built a Java-based algorithms practice repository. It covers balanced binary search trees, priority-queue heaps, two comparison sorting algorithms, and a backtracking problem. I can compile the examples together and run each one independently to demonstrate its operations and complexity.”

Only describe code you have personally run and can explain. Be ready to trace the code on a small input instead of memorising definitions.

## 2. Technology and implementation

| Area | Technology / technique | Why it is used |
| --- | --- | --- |
| Language | Java | Demonstrates object-oriented programming, arrays, recursion, and console input/output |
| Build and execution | JDK (`javac`, `java`) | Compiles source files and runs each class |
| Data structure | AVL tree | Maintains search-tree balance using rotations |
| Data structure | Max heap and min heap | Maintain priority ordering in an array representation |
| Sorting | Merge sort | Demonstrates divide, recursively sort, and merge |
| Sorting | Quick sort | Demonstrates partitioning and in-place recursive sorting |
| Search strategy | Backtracking for N-Queens | Extends a candidate solution and reverses choices when a constraint is violated |

There is no database, server, browser frontend, cloud service, or external library dependency in this repository.

## 3. Program-by-program workflow

### AVL tree (`AVLTree.java`)

1. Read a menu choice from the console.
2. On insertion, follow binary-search-tree ordering to find the insertion position.
3. Update node heights while returning through recursive calls.
4. Calculate `height(left) - height(right)` for each affected node.
5. Apply an LL, RR, LR, or RL rotation when the balance factor is outside `-1..1`.
6. Search follows left-smaller / right-larger ordering. Traversal methods visit nodes in inorder, preorder, or postorder sequence.

Key point: inorder traversal of a binary search tree prints values in sorted order. AVL balancing keeps search and insertion logarithmic in the number of nodes.

### Max heap and min heap (`HeapMaxDemo.java`, `HeapMinDemo.java`)

The programs represent a complete binary tree using a zero-based array:

- Parent index: `(i - 1) / 2`
- Left child index: `2 * i + 1`
- Right child index: `2 * i + 2`

Insertion puts a new value at the end and moves it upward until the heap property is restored. Removal saves the root, moves the last value to the root, and moves it downward until the property is restored. A max heap keeps the largest value at the root; a min heap keeps the smallest value there.

Key point: a heap is not a fully sorted array. It guarantees parent-child priority ordering, not sorted order across every pair.

### Merge sort (`MergeSortDemo.java`)

1. Read the array size and values.
2. Split the current range into two halves.
3. Recursively sort both halves.
4. Merge the sorted halves into the original array.
5. Continue until the complete array is sorted.

Time complexity is `O(n log n)` in best, average, and worst cases. The implementation uses `O(n)` temporary storage. Selecting the left-side item when keys are equal preserves stability.

### Quick sort (`QuickSortDemo.java`)

1. Read the array size and values.
2. Choose a pivot in the current range.
3. Partition values so elements less than or equal to the pivot come before it and larger values come after it.
4. Recursively sort the ranges around the pivot.

Average time complexity is `O(n log n)`. Worst-case time is `O(n²)` when partitions are highly unbalanced. The implementation sorts in place but uses recursion.

### N-Queens (`NQueens.java`)

1. Read board size `N`.
2. Place one queen in each row.
3. Before placing a queen, check whether its column or either diagonal is already occupied.
4. Mark the selected column and diagonals, then recurse to the next row.
5. When a later row has no valid column, backtrack by unmarking the previous choice and trying another column.
6. When all rows are filled, print the board as one valid solution.

Boolean arrays make column and diagonal checks constant-time. The search is exponential; the number of possible arrangements grows rapidly with `N`.

## 4. How to run during a demonstration

Compile once:

```bash
mkdir -p out
javac -d out *.java
```

Run one class at a time:

```bash
java -cp out MergeSortDemo
java -cp out QuickSortDemo
java -cp out AVLTree
java -cp out HeapMaxDemo
java -cp out HeapMinDemo
java -cp out NQueens
```

Useful demonstration inputs:

- Merge sort: size `5`, followed by `9 2 7 1 4`.
- Quick sort: size `6`, followed by `5 3 1 4 2 6`.
- AVL tree: insert `30`, `20`, `10`, then display inorder and preorder to discuss rotation.
- N-Queens: enter `4` to show the two valid solutions.
- Heap demos: run without input; each inserts sample values and removes the root once.

## 5. Interview and viva questions

**Q1. Why does an AVL tree need rotations?**  
Rotations restore the height-balance condition after insertion while preserving binary-search-tree ordering.

**Q2. What are the four AVL imbalance cases?**  
Left-left, right-right, left-right, and right-left. The first two use one rotation; the latter two use two rotations.

**Q3. Is a heap sorted?**  
No. It only guarantees that each parent has priority over its children. The root is the maximum in a max heap or the minimum in a min heap.

**Q4. Why is heap insertion `O(log n)`?**  
A value can move only along the height of a complete binary tree, which is logarithmic.

**Q5. What makes merge sort stable?**  
When equal keys are compared, taking the left-side item first preserves the original relative order of equal values.

**Q6. What is quick sort's worst case?**  
`O(n²)`, when the chosen pivot repeatedly creates very unbalanced partitions. Randomized or median-based pivot selection can reduce the likelihood of this case.

**Q7. What is backtracking?**  
A search technique that extends a partial candidate, checks constraints, and reverses the last choice when it cannot lead to a valid solution.

**Q8. How does N-Queens check diagonals?**  
For row `r` and column `c`, diagonal identifiers are based on `r - c` and `r + c`. The program tracks whether each diagonal is occupied.

**Q9. Why use separate programs instead of one menu-driven application?**  
Each algorithm can be compiled, tested, and studied independently, keeping each lab example focused on one concept.

**Q10. What would you improve next?**  
Add automated tests for empty inputs, duplicate values, sorted and reverse-sorted arrays, AVL rotation cases, heap underflow/overflow, and N-Queens board sizes. Add a benchmark harness before comparing performance.

## 6. Honest limitations to mention

- These examples are educational demonstrations, not production-ready libraries.
- Quick sort uses a fixed pivot rule and therefore has a quadratic worst case.
- N-Queens output grows rapidly; large board sizes can take a long time and print many boards.
- The heap demos use fixed sample values and capacities rather than a user-driven menu.
- There is no automated test suite yet. Compilation verifies syntax and type correctness, but it does not prove every algorithmic edge case.

## 7. A practical interview walkthrough

1. Start with the README and explain that the repository is a set of independent algorithm demonstrations.
2. Run Merge Sort and Quick Sort on the same input, then compare stability, extra memory, and worst-case complexity.
3. Run the max heap and min heap and show how their roots differ for the same set of values.
4. Insert `30`, `20`, and `10` into the AVL tree and explain why a right rotation is required.
5. Run N-Queens with `N = 4` and explain how the algorithm marks constraints and backtracks.
6. Finish by explaining what tests and performance measurements you would add next.

Do not claim that the repository has a graphical interface, database, API, or deployment pipeline; those are not part of this project.
