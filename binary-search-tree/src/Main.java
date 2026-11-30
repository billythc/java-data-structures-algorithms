import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 7) {
            System.out.println("\n--- BST Menu ---");
            System.out.println("1. Create BST (1-7)");
            System.out.println("2. Add node");
            System.out.println("3. Delete node");
            System.out.println("4. Print InOrder");
            System.out.println("5. Print PreOrder");
            System.out.println("6. Print PostOrder");
            System.out.println("7. Exit");
            System.out.print("Choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> bst.createInitialTree();
                case 2 -> {
                    System.out.print("Value: ");
                    bst.insert(scanner.nextInt());
                }
                case 3 -> {
                    System.out.print("Value: ");
                    bst.delete(scanner.nextInt());
                }
                case 4 -> bst.inorder();
                case 5 -> bst.preorder();
                case 6 -> bst.postorder();
                case 7 -> System.out.println("Goodbye!");
            }
        }
        scanner.close();
    }
}