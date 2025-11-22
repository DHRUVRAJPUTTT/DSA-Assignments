import java.util.Scanner;

public class question_1 {
    private static int[] arr;
    private static int size = 0; // Number of elements currently in the array
    private static final int CAPACITY = 100; // Maximum capacity of the array

    public static void main(String[] args) {
        arr = new int[CAPACITY];
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n---MENU---");
            System.out.println("1. CREATE");
            System.out.println("2. DISPLAY");
            System.out.println("3. INSERT");
            System.out.println("4. DELETE");
            System.out.println("5. LINEAR SEARCH");
            System.out.println("6. EXIT");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    create(scanner);
                    break;
                case 2:
                    display();
                    break;
                case 3:
                    insert(scanner);
                    break;
                case 4:
                    delete(scanner);
                    break;
                case 5:
                    linearSearch(scanner);
                    break;
                case 6:
                    System.out.println("Exiting program. Goodbye! 👋");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);

        scanner.close();
    }

    // 1. CREATE an array
    public static void create(Scanner scanner) {
        System.out.print("Enter the number of elements to create: ");
        size = scanner.nextInt();
        if (size > CAPACITY) {
            System.out.println("Cannot create an array larger than capacity " + CAPACITY);
            size = 0;
            return;
        }
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.println("Array created successfully.");
    }

    // 2. DISPLAY the array
    public static void display() {
        if (size == 0) {
            System.out.println("Array is empty.");
            return;
        }
        System.out.print("Array elements: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 3. INSERT an element at a specific position
    public static void insert(Scanner scanner) {
        if (size == CAPACITY) {
            System.out.println("Array is full. Cannot insert.");
            return;
        }
        System.out.print("Enter the position to insert (1 to " + (size + 1) + "): ");
        int pos = scanner.nextInt();
        System.out.print("Enter the element to insert: ");
        int element = scanner.nextInt();

        // Position is 1-based for user, convert to 0-based index
        if (pos < 1 || pos > size + 1) {
            System.out.println("Invalid position.");
            return;
        }
        
        // Shift elements to the right
        for (int i = size - 1; i >= pos - 1; i--) {
            arr[i + 1] = arr[i];
        }
        arr[pos - 1] = element;
        size++;
        System.out.println("Element inserted successfully.");
    }

    // 4. DELETE an element from a specific position
    public static void delete(Scanner scanner) {
        if (size == 0) {
            System.out.println("Array is empty. Cannot delete.");
            return;
        }
        System.out.print("Enter the position to delete (1 to " + size + "): ");
        int pos = scanner.nextInt();

        if (pos < 1 || pos > size) {
            System.out.println("Invalid position.");
            return;
        }

        // Shift elements to the left
        for (int i = pos - 1; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
        System.out.println("Element deleted successfully.");
    }

    // 5. LINEAR SEARCH for an element
    public static void linearSearch(Scanner scanner) {
        if (size == 0) {
            System.out.println("Array is empty.");
            return;
        }
        System.out.print("Enter the element to search: ");
        int element = scanner.nextInt();
        
        for (int i = 0; i < size; i++) {
            if (arr[i] == element) {
                System.out.println("Element found at position " + (i + 1) + ".");
                return;
            }
        }
        System.out.println("Element not found in the array.");
    }
}