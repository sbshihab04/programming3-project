package searchingsortingalgorithm.search;

import java.util.Scanner;

public class BinarySearch {

    public static void execute(Scanner scanner) {
        int[] array = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.print("In the list are values 0, ..., 9; which value would you like to search with binary search? ");
        int searchValue = scanner.nextInt();

        int index = search(array, searchValue);

        if (index != -1) {
            System.out.println("\nFound");
        } else {
            System.out.println("\nNot found");
        }
    }

    private static int search(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
                return mid;
            } else if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}