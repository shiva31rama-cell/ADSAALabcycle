import java.util.Scanner;

/** Interactive AVL tree supporting insertion, search, and traversals. */
public class AVLTree {
    private static final class Node {
        private final int value;
        private int height;
        private Node left;
        private Node right;

        private Node(int value) {
            this.value = value;
            this.height = 0;
        }
    }

    private Node root;

    public void insert(int value) {
        root = insert(root, value);
    }

    public boolean contains(int value) {
        Node current = root;
        while (current != null) {
            if (value == current.value) {
                return true;
            }
            current = value < current.value ? current.left : current.right;
        }
        return false;
    }

    public void printInorder() {
        traverseInorder(root);
        System.out.println();
    }

    public void printPreorder() {
        traversePreorder(root);
        System.out.println();
    }

    public void printPostorder() {
        traversePostorder(root);
        System.out.println();
    }

    private Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else if (value > node.value) {
            node.right = insert(node.right, value);
        } else {
            return node;
        }

        updateHeight(node);
        int balance = balanceFactor(node);

        if (balance > 1 && value < node.left.value) {
            return rotateRight(node);
        }
        if (balance < -1 && value > node.right.value) {
            return rotateLeft(node);
        }
        if (balance > 1 && value > node.left.value) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (balance < -1 && value < node.right.value) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    private Node rotateRight(Node rootNode) {
        Node newRoot = rootNode.left;
        Node transferredSubtree = newRoot.right;
        newRoot.right = rootNode;
        rootNode.left = transferredSubtree;
        updateHeight(rootNode);
        updateHeight(newRoot);
        return newRoot;
    }

    private Node rotateLeft(Node rootNode) {
        Node newRoot = rootNode.right;
        Node transferredSubtree = newRoot.left;
        newRoot.left = rootNode;
        rootNode.right = transferredSubtree;
        updateHeight(rootNode);
        updateHeight(newRoot);
        return newRoot;
    }

    private static void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    private static int height(Node node) {
        return node == null ? -1 : node.height;
    }

    private static int balanceFactor(Node node) {
        return height(node.left) - height(node.right);
    }

    private static void traverseInorder(Node node) {
        if (node != null) {
            traverseInorder(node.left);
            System.out.print(node.value + " ");
            traverseInorder(node.right);
        }
    }

    private static void traversePreorder(Node node) {
        if (node != null) {
            System.out.print(node.value + " ");
            traversePreorder(node.left);
            traversePreorder(node.right);
        }
    }

    private static void traversePostorder(Node node) {
        if (node != null) {
            traversePostorder(node.left);
            traversePostorder(node.right);
            System.out.print(node.value + " ");
        }
    }

    public static void main(String[] args) {
        AVLTree tree = new AVLTree();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\nAVL Tree Operations");
                System.out.println("1. Insert an element");
                System.out.println("2. Search for an element");
                System.out.println("3. Inorder traversal");
                System.out.println("4. Preorder traversal");
                System.out.println("5. Postorder traversal");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid integer choice.");
                    break;
                }
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter value: ");
                        if (scanner.hasNextInt()) {
                            tree.insert(scanner.nextInt());
                        } else {
                            System.out.println("Invalid value.");
                            return;
                        }
                    }
                    case 2 -> {
                        System.out.print("Enter value to search: ");
                        if (scanner.hasNextInt()) {
                            int value = scanner.nextInt();
                            System.out.println(tree.contains(value) ? "Key found." : "Key not found.");
                        } else {
                            System.out.println("Invalid value.");
                            return;
                        }
                    }
                    case 3 -> tree.printInorder();
                    case 4 -> tree.printPreorder();
                    case 5 -> tree.printPostorder();
                    case 6 -> {
                        System.out.println("Exiting.");
                        return;
                    }
                    default -> System.out.println("Choose a number from 1 to 6.");
                }
            }
        }
    }
}
