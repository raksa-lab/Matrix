package HomeWork;

import java.util.Scanner;

// Matrix Addition
class MatrixAddition {
    int[][] A;
    public MatrixAddition(int[][] A) {
        this.A = A;
    }
    public int[][] add(int[][] B) {
        int rows = A.length;
        int cols = A[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result[i][j] = A[i][j] + B[i][j];

        return result;
    }
}

// Matrix Subtraction
class MatrixSubtraction {
    int[][] A;
    public MatrixSubtraction(int[][] A) {
        this.A = A;
    }
    public int[][] subtract(int[][] B) {
        int rows = A.length;
        int cols = A[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result[i][j] = A[i][j] - B[i][j];
        return result;
    }
}

// ===== Matrix Multiplication =====
class MatrixMultiplication {
    int[][] A;
    public MatrixMultiplication(int[][] A) {
        this.A = A;
    }
    public int[][] multiply(int[][] B) {
        int rowsA = A.length;
        int colsA = A[0].length;
        int rowsB = B.length;
        int colsB = B[0].length;

        if (colsA != rowsB) {
            System.out.println("Invalid size for multiplication!");
            return null;
        }
        int[][] result = new int[rowsA][colsB];
        for (int i = 0; i < rowsA; i++)
            for (int j = 0; j < colsB; j++)
                for (int k = 0; k < colsA; k++)
                    result[i][j] += A[i][k] * B[k][j];

        return result;
    }
}

// ===== Matrix Transpose =====
class MatrixTranspose {
    int[][] A;

    public MatrixTranspose(int[][] A) {
        this.A = A;
    }
    public int[][] transpose() {
        int rows = A.length;
        int cols = A[0].length;
        int[][] result = new int[cols][rows];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result[j][i] = A[i][j];

        return result;
    }
}
public class Matrix {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Matrix Operations Menu =====");
            System.out.println("1. Matrix Addition");
            System.out.println("2. Matrix Subtraction");
            System.out.println("3. Matrix Multiplication");
            System.out.println("4. Matrix Transpose");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1: Addition();        break;
                case 2: Subtraction();     break;
                case 3: Multiplication();  break;
                case 4: Transpose();       break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
        input.close();
    }

    // Read matrix from keyboard
    static int[][] readMatrix(String name, int rows, int cols) {
        int[][] matrix = new int[rows][cols];
        System.out.println("Enter elements of Matrix " + name + " (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) {
                System.out.print("  [" + i + "][" + j + "]: ");
                matrix[i][j] = input.nextInt();
            }
        return matrix;
    }

    // Print matrix
    static void printMatrix(int[][] matrix, String label) {
        System.out.println("\n" + label + ":");
        for (int[] row : matrix) {
            System.out.print("  ");
            for (int val : row)
                System.out.printf("%6d", val);
            System.out.println();
        }
    }

    // Operations
    static void Addition() {
        System.out.print("\nEnter rows: ");    int rows = input.nextInt();
        System.out.print("Enter columns: ");  int cols = input.nextInt();

        int[][] A = readMatrix("A", rows, cols);
        int[][] B = readMatrix("B", rows, cols);

        int[][] result = new MatrixAddition(A).add(B);

        printMatrix(A, "Matrix A");
        printMatrix(B, "Matrix B");
        printMatrix(result, "Result (A + B)");
    }
    static void Subtraction() {
        System.out.print("\nEnter rows: ");    int rows = input.nextInt();
        System.out.print("Enter columns: ");  int cols = input.nextInt();

        int[][] A = readMatrix("A", rows, cols);
        int[][] B = readMatrix("B", rows, cols);

        int[][] result = new MatrixSubtraction(A).subtract(B);

        printMatrix(A, "Matrix A");
        printMatrix(B, "Matrix B");
        printMatrix(result, "Result (A - B)");
    }

    static void Multiplication() {
        System.out.print("\nEnter rows of A: ");               int rowsA = input.nextInt();
        System.out.print("Enter columns of A (= rows of B): "); int colsA = input.nextInt();
        System.out.print("Enter columns of B: ");              int colsB = input.nextInt();

        int[][] A = readMatrix("A", rowsA, colsA);
        int[][] B = readMatrix("B", colsA, colsB);

        int[][] result = new MatrixMultiplication(A).multiply(B);

        if (result != null) {
            printMatrix(A, "Matrix A");
            printMatrix(B, "Matrix B");
            printMatrix(result, "Result (A x B)");
        }
    }
    static void Transpose() {
        System.out.print("\nEnter rows: ");    int rows = input.nextInt();
        System.out.print("Enter columns: ");  int cols = input.nextInt();

        int[][] A = readMatrix("A", rows, cols);

        int[][] result = new MatrixTranspose(A).transpose();

        printMatrix(A, "Matrix A");
        printMatrix(result, "Transposed Matrix (A^T)");
    }
}