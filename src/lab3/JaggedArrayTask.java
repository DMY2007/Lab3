package lab3;

public class JaggedArrayTask {
    public static void run() {
        System.out.println("\n--- Part C: Jagged array ---");

        int jagRows = 4;
        int jagBase = 3;

        int[][] arr = new int[jagRows][];

        for (int i = 0; i < arr.length; i++) {
            int length = jagBase + (i % 3);
            arr[i] = new int[length];

            for (int k = 0; k < arr[i].length; k++) {
                arr[i][k] = (i + 1) * 100 + (k + 1);
            }
        }

        System.out.println("Jagged array:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Row " + i + ": ");

            for (int k = 0; k < arr[i].length; k++) {
                System.out.print(arr[i][k] + " ");
            }

            System.out.println();
        }
    }
}