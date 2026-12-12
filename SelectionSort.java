package searchingsortingalgorithm.sort;

import searchingsortingalgorithm.util.ComparableInteger;

public class SelectionSort {

    public static void sort(ComparableInteger[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j].compareTo(array[minIndex]) < 0) {
                    minIndex = j;
                }
            }

            ComparableInteger temp = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temp;
        }
    }
}