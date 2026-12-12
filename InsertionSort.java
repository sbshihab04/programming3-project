package searchingsortingalgorithm.sort;

import searchingsortingalgorithm.util.ArrayUtilities;
import searchingsortingalgorithm.util.ComparableInteger;

public class InsertionSort {

    public static void execute() {
        int[] array = ArrayUtilities.generateRandomArray(10, -100, 100);

        System.out.println("Data set before insertion sorting:");
        ArrayUtilities.printArrayInLine(array);

        sort(array);

        System.out.println("\nData set after insertion sorting:");
        ArrayUtilities.printArrayInLine(array);
        System.out.println();
    }

    public static void sort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    public static void sort(ComparableInteger[] array) {
        for (int i = 1; i < array.length; i++) {
            ComparableInteger key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j].compareTo(key) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }
}