package lab3;

public class Array2DTask {
    public static void run() {
        System.out.println("\n--- Part B: Two-dimensional array ---");

        int rows = 4;
        int cols = 6;

        int[][] m = new int[rows][cols];

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = (i + 1) * 10 + (j + 1);
            }
        }

        System.out.println("Initial matrix:");
        printMatrix(m);

        int row1 = 1;
        int row2 = 2;

        int[] tempRow = m[row1];
        m[row1] = m[row2];
        m[row2] = tempRow;

        System.out.println("After swap rows 1 and 2:");
        printMatrix(m);

        int col1 = 2;
        int col2 = 5;

        for (int i = 0; i < m.length; i++) {
            int temp = m[i][col1];
            m[i][col1] = m[i][col2];
            m[i][col2] = temp;
        }

        System.out.println("After swap columns 2 and 5:");
        printMatrix(m);
    }

    public static void printMatrix(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }

            System.out.println();
        }
    }
}