import java.util.Scanner;

public class question8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements of array: ");
        int num = sc.nextInt();
        int[] arr = new int[num];
        System.out.println("\nEnter elements of the array");
        for (int i = 0; i < num; i++) {
            arr[i] = sc.nextInt();
        }
        int distinct_elements = 0;
        for (int i = 0; i < num; i++) {
            boolean found = false;
            for (int j = i + 1; j < num; j++) {
                if (arr[i] == arr[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                distinct_elements += 1;
            }
        }
        System.out.println("Distinct elements: " + distinct_elements);
        sc.close();
    }
}