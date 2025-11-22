public class question3 {
    public static int findMissing(int[] arr) {
        // Handle empty or null arrays
        if (arr == null || arr.length == 0) {
            return -1; 
        }

        int low = 0;
        int high = arr.length - 1;
        int startValue = arr[0]; 

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == mid + startValue) {

                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low + startValue;
    }

    public static void main(String[] args) {
        int[] array = {11, 12, 13, 14,15, 16, 17,19};
        int missingNumber = findMissing(array);
        System.out.println("The array is: [11, 12, 13, 14, 16, 17]");
        System.out.println("The missing number is: " + missingNumber); // 18
    }
}