import java.util.Arrays;

public class question_2 {

    public static int removeDuplicates(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }

        int uniqueIndex = 0; 
        
        for (int i = 1; i < arr.length; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j <= uniqueIndex; j++) {
                if (arr[i] == arr[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            
            // If it's not a duplicate, add it to the unique part of the array
            if (!isDuplicate) {
                uniqueIndex++;
                arr[uniqueIndex] = arr[i];
            }
        }
        // The new size of the array with unique elements is uniqueIndex + 1
        return uniqueIndex + 1;
    }

    public static void main(String[] args) {
        int[] originalArray = {10, 20, 20, 30, 40, 40, 40, 50, 50};
        System.out.println("Original Array: " + Arrays.toString(originalArray));

        int newSize = removeDuplicates(originalArray);

        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < newSize; i++) {
            System.out.print(originalArray[i] + " ");
        }
        System.out.println();
    }
}