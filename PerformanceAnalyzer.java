package searchingsortingalgorithm.analysis;

import searchingsortingalgorithm.sort.*;
import searchingsortingalgorithm.util.ArrayUtilities;
import searchingsortingalgorithm.util.ComparableInteger;

public class PerformanceAnalyzer {

    public static void execute() {
        int baseSize = 1000;
        int multiplier = 10;

        // Print header with column numbers
        System.out.printf("%-35s", "");
        for (int i = 1; i <= multiplier; i++) {
            System.out.printf("%-15d", baseSize * i);
        }
        System.out.println();

        // Test algorithms in the order shown in screenshot
        testAlgorithm("bubbleSort", baseSize, multiplier, "bubble");
        testAlgorithm("insertionSort", baseSize, multiplier, "insertion");
        testAlgorithm("mergeSort", baseSize, multiplier, "merge");
        testAlgorithm("quickSort", baseSize, multiplier, "quick");
        testAlgorithm("selectionSort", baseSize, multiplier, "selection");
    }

    private static void testAlgorithm(String name, int baseSize, int multiplier, String type) {
        long[] comparisons = new long[multiplier];
        long[] milliseconds = new long[multiplier];
        for (int i = 1; i <= multiplier; i++) {
            int size = baseSize * i;
            ComparableInteger[] arr = ArrayUtilities.generateComparableArray(size);
            ComparableInteger.resetComparisons();

            long start = System.nanoTime();
            sortArray(arr, type);
            milliseconds[i - 1] = (System.nanoTime() - start) / 1_000_000;
            comparisons[i - 1] = ComparableInteger.getComparisons();
        }

        printResults(name + ",random,comparisons", comparisons);
        printResults(name + ",random,ms", milliseconds);
    }

    private static void printResults(String label, long[] results) {
        System.out.printf("%-35s", label);
        for (long result : results) {
            System.out.printf("%-15d", result);
        }
        System.out.println();
    }

    private static void sortArray(ComparableInteger[] arr, String type) {
        switch (type) {
            case "bubble":
                BubbleSort.sort(arr);
                break;
            case "insertion":
                InsertionSort.sort(arr);
                break;
            case "merge":
                MergeSort.sort(arr, 0, arr.length - 1);
                break;
            case "quick":
                QuickSort.sort(arr, 0, arr.length - 1);
                break;
            case "selection":
                SelectionSort.sort(arr);
                break;
        }
    }
}
