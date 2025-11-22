import java.util.Arrays;
import java.util.Comparator;

public class question6 {
    static final int MAX_NON_ZERO = 100;
    static final int MAX_MATRIX_DIM = 100;

    static void printSparseMatrix(int[][] matrix, int numNonZero) {
        System.out.println("Row\tCol\tValue");
        for (int i = 0; i < numNonZero; ++i) {
            System.out.println(matrix[i][0] + "\t" + matrix[i][1] + "\t" + matrix[i][2]);
        }
    }

    static Comparator<int[]> tripletComparator = new Comparator<int[]>() {
        public int compare(int[] a, int[] b) {
            if (a[0] != b[0])
                return Integer.compare(a[0], b[0]);
            return Integer.compare(a[1], b[1]);
        }
    };

    static int transposeSparseMatrix(int[][] matrix, int numNonZero, int[][] transposedMatrix) {
        for (int i = 0; i < numNonZero; ++i) {
            transposedMatrix[i][0] = matrix[i][1];
            transposedMatrix[i][1] = matrix[i][0];
            transposedMatrix[i][2] = matrix[i][2];
        }
        Arrays.sort(transposedMatrix, 0, numNonZero, tripletComparator);
        return numNonZero;
    }

    static int addSparseMatrices(int[][] matrixA, int numNonZeroA,
            int[][] matrixB, int numNonZeroB,
            int[][] resultMatrix) {
        int i = 0, j = 0, k = 0;
        while (i < numNonZeroA && j < numNonZeroB) {
            if (matrixA[i][0] == matrixB[j][0] && matrixA[i][1] == matrixB[j][1]) {
                int sum = matrixA[i][2] + matrixB[j][2];
                if (sum != 0) {
                    resultMatrix[k][0] = matrixA[i][0];
                    resultMatrix[k][1] = matrixA[i][1];
                    resultMatrix[k][2] = sum;
                    k++;
                }
                i++;
                j++;
            } else if (matrixA[i][0] < matrixB[j][0] ||
                    (matrixA[i][0] == matrixB[j][0] && matrixA[i][1] < matrixB[j][1])) {
                resultMatrix[k][0] = matrixA[i][0];
                resultMatrix[k][1] = matrixA[i][1];
                resultMatrix[k][2] = matrixA[i][2];
                k++;
                i++;
            } else {
                resultMatrix[k][0] = matrixB[j][0];
                resultMatrix[k][1] = matrixB[j][1];
                resultMatrix[k][2] = matrixB[j][2];
                k++;
                j++;
            }
        }
        while (i < numNonZeroA) {
            resultMatrix[k][0] = matrixA[i][0];
            resultMatrix[k][1] = matrixA[i][1];
            resultMatrix[k][2] = matrixA[i][2];
            k++;
            i++;
        }
        while (j < numNonZeroB) {
            resultMatrix[k][0] = matrixB[j][0];
            resultMatrix[k][1] = matrixB[j][1];
            resultMatrix[k][2] = matrixB[j][2];
            k++;
            j++;
        }
        return k;
    }

    static int multiplySparseMatricesUsingTranspose(int[][] matrixA, int numNonZeroA, int rowsA, int colsA,
            int[][] matrixB, int numNonZeroB, int rowsB, int colsB,
            int[][] resultMatrix) {
        if (colsA != rowsB) {
            System.out.println("Error: Matrices cannot be multiplied. Columns of A must equal rows of B.");
            return 0;
        }
        int[][] transposedB = new int[MAX_NON_ZERO][3];
        int numNonZeroTransposedB = transposeSparseMatrix(matrixB, numNonZeroB, transposedB);
        int k_prod = 0;
        for (int i_A = 0; i_A < numNonZeroA; ++i_A) {
            int a_row = matrixA[i_A][0];
            int a_col = matrixA[i_A][1];
            int a_val = matrixA[i_A][2];
            for (int i_B = 0; i_B < numNonZeroTransposedB; ++i_B) {
                int b_row = transposedB[i_B][0];
                int b_col = transposedB[i_B][1];
                int b_val = transposedB[i_B][2];
                if (a_col == b_col) {
                    boolean found = false;
                    for (int r = 0; r < k_prod; ++r) {
                        if (resultMatrix[r][0] == a_row && resultMatrix[r][1] == b_row) {
                            resultMatrix[r][2] += (a_val * b_val);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        resultMatrix[k_prod][0] = a_row;
                        resultMatrix[k_prod][1] = b_row;
                        resultMatrix[k_prod][2] = a_val * b_val;
                        k_prod++;
                    }
                }
            }
        }
        return k_prod;
    }

    public static void main(String[] args) {
        int[][] matrixA = new int[MAX_NON_ZERO][3];
        int numNonZeroA = 3;
        int rowsA = 3, colsA = 3;
        matrixA[0][0] = 0;
        matrixA[0][1] = 0;
        matrixA[0][2] = 15;
        matrixA[1][0] = 1;
        matrixA[1][1] = 1;
        matrixA[1][2] = 11;
        matrixA[2][0] = 1;
        matrixA[2][1] = 2;
        matrixA[2][2] = 3;
        System.out.println("--- Matrix A ---");
        printSparseMatrix(matrixA, numNonZeroA);

        int[][] matrixB = new int[MAX_NON_ZERO][3];
        int numNonZeroB = 4;
        int rowsB = 3, colsB = 3;
        matrixB[0][0] = 0;
        matrixB[0][1] = 0;
        matrixB[0][2] = 5;
        matrixB[1][0] = 0;
        matrixB[1][1] = 1;
        matrixB[1][2] = 6;
        matrixB[2][0] = 1;
        matrixB[2][1] = 1;
        matrixB[2][2] = 7;
        matrixB[3][0] = 2;
        matrixB[3][1] = 2;
        matrixB[3][2] = 8;
        System.out.println("\n--- Matrix B ---");
        printSparseMatrix(matrixB, numNonZeroB);

        int[][] sumMatrix = new int[MAX_NON_ZERO * 2][3];
        int numNonZeroSum = addSparseMatrices(matrixA, numNonZeroA,
                matrixB, numNonZeroB, sumMatrix);
        System.out.println("\n--- Sum of Matrix A and Matrix B ---");
        printSparseMatrix(sumMatrix, numNonZeroSum);

        int[][] productMatrix = new int[MAX_MATRIX_DIM * MAX_MATRIX_DIM][3];
        int numNonZeroProduct = multiplySparseMatricesUsingTranspose(matrixA, numNonZeroA, rowsA, colsA,
                matrixB, numNonZeroB, rowsB, colsB, productMatrix);
        System.out.println("\n--- Product of Matrix A and Matrix B ---");
        printSparseMatrix(productMatrix, numNonZeroProduct);
    }
}