import java.util.Scanner;

public class question7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the no. of elements of array: ");
        int num = scanner.nextInt();

        int[] arr = new int[num];

        System.out.println("\nEnter elements of the array");
        for (int i = 0; i < num; i++) {
            arr[i] = scanner.nextInt();
        }

        int inversion_count = 0;
        for (int i = 0; i < num - 1; i++) {
            for (int j = i + 1; j < num; j++) {
                if (arr[i] > arr[j]) {
                    inversion_count++;
                }
            }
        }

        System.out.println("Inversion count: " + inversion_count);

        scanner.close();
    }
}
