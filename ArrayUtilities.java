package searchingsortingalgorithm.util;

import java.util.Random;

public class ArrayUtilities {
    private static Random random = new Random();

    public static int[] generateRandomArray(int size, int min, int max) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(max - min + 1) + min;
        }
        return array;
    }

    public static ComparableInteger[] generateComparableArray(int size) {
        ComparableInteger[] array = new ComparableInteger[size];
        for (int i = 0; i < size; i++) {
            array[i] = new ComparableInteger(random.nextInt(10000));
        }
        return array;
    }

    public static void printArrayInLine(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(" ");
            }
        }
    }
}