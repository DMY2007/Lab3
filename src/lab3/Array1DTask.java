package lab3;

import java.util.Arrays;

public class Array1DTask {
    public static void run() {
        System.out.println("\n--- Part A: One-dimensional array ---");

        int n = 13;
        int a = 2;
        int b = 11;

        int[] x = new int[n];

        for (int i = 0; i < x.length; i++) {
            x[i] = a * i - b;
        }

        System.out.println("Initial array:");
        System.out.println(Arrays.toString(x));

        int min = x[0];
        int max = x[0];

        for (int i = 1; i < x.length; i++) {
            if (x[i] < min) {
                min = x[i];
            }

            if (x[i] > max) {
                max = x[i];
            }
        }

        int sum = 0;

        for (int value : x) {
            sum += value;
        }

        System.out.println("Min = " + min);
        System.out.println("Max = " + max);
        System.out.println("Sum = " + sum);

        Arrays.sort(x);

        System.out.println("Sorted array:");
        System.out.println(Arrays.toString(x));

        int i1 = 4;
        int i2 = 12;

        int temp = x[i1];
        x[i1] = x[i2];
        x[i2] = temp;

        System.out.println("After swap elements with indexes 4 and 12:");
        System.out.println(Arrays.toString(x));

        int count = 0;

        for (int value : x) {
            if (value % 2 != 0) {
                count++;
            }
        }

        int[] compressed = new int[count];
        int index = 0;

        for (int value : x) {
            if (value % 2 != 0) {
                compressed[index] = value;
                index++;
            }
        }

        System.out.println("Compressed array without even elements:");
        System.out.println(Arrays.toString(compressed));

        System.out.println("\nCopying arrays:");

        int[] copyByReference = compressed;
        int[] copyByClone = compressed.clone();
        int[] copyByCopyOf = Arrays.copyOf(compressed, compressed.length);

        int[] copyByArraycopy = new int[compressed.length];
        System.arraycopy(compressed, 0, copyByArraycopy, 0, compressed.length);

        System.out.println("Original compressed array:");
        System.out.println(Arrays.toString(compressed));

        System.out.println("Copy by reference:");
        System.out.println(Arrays.toString(copyByReference));

        System.out.println("Copy by clone:");
        System.out.println(Arrays.toString(copyByClone));

        System.out.println("Copy by Arrays.copyOf:");
        System.out.println(Arrays.toString(copyByCopyOf));

        System.out.println("Copy by System.arraycopy:");
        System.out.println(Arrays.toString(copyByArraycopy));

        System.out.println("Arrays.equals(compressed, copyByClone) = "
                + Arrays.equals(compressed, copyByClone));

        System.out.println("Arrays.equals(copyByCopyOf, copyByArraycopy) = "
                + Arrays.equals(copyByCopyOf, copyByArraycopy));
    }
}