import java.util.Scanner;

public class question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Diagonal Matrix
        System.out.print("\nEnter the order of Diagonal Matrix : ");
        int n = sc.nextInt();
        int[] diagArr = new int[n];
        System.out.print("\nEnter the diagonal elements of a matrix : ");
        for (int i = 0; i < n; i++) {
            diagArr[i] = sc.nextInt();
        }
        System.out.println("The Diagonal Matrix Is : ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    System.out.print(diagArr[i] + " ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }

        // Tri-diagonal Matrix
        System.out.print("\nEnter the order of tridiagonal matrix : ");
        n = sc.nextInt();
        int[] triArr = new int[3 * n - 2];
        System.out.print("\nEnter the non zero elements of tridiagonal matrix : ");
        for (int i = 0; i < (3 * n - 2); i++) {
            triArr[i] = sc.nextInt();
        }
        System.out.println("\nThe tridiagonal matrix is : ");
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (Math.abs(i - j) <= 1) {
                    System.out.print(triArr[count] + " ");
                    count++;
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }

        // Lower Triangular Matrix
        System.out.print("Enter the size of lower triangular matrix: ");
        n = sc.nextInt();
        int[] lowerArr = new int[n * (n + 1) / 2];
        System.out.print("Enter the non zero elements row wise: ");
        for (int i = 0; i < lowerArr.length; i++) {
            lowerArr[i] = sc.nextInt();
        }
        count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i - j >= 0) {
                    System.out.print(lowerArr[count] + " ");
                    count++;
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }

        // Upper Triangular Matrix
        System.out.print("Enter the size of upper triangular matrix: ");
        n = sc.nextInt();
        int[] upperArr = new int[n * (n + 1) / 2];
        System.out.print("Enter the non zero elements row wise: ");
        for (int i = 0; i < upperArr.length; i++) {
            upperArr[i] = sc.nextInt();
        }
        count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j - i >= 0) {
                    System.out.print(upperArr[count] + " ");
                    count++;
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }

        // Symmetric Matrix
        System.out.print("Enter the size of symmetric matrix: ");
        n = sc.nextInt();
        int[] symArr = new int[n * (n + 1) / 2];
        System.out.println("Enter the non zero elements row wise:");
        for (int i = 0; i < symArr.length; i++) {
            System.out.print(": ");
            symArr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int idx;
                if (j - i >= 0) {
                    idx = i * n - (i * (i - 1)) / 2 + (j - i);
                } else {
                    idx = j * n - (j * (j - 1)) / 2 + (i - j);
                }
                System.out.print(symArr[idx] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}