package searchingsortingalgorithm.search;

import java.util.Scanner;

public class LinearSearch {

    public static void execute(Scanner scanner) {
        int[] array = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.print("In the list are values 0, ..., 9; which value would you like to search with linear search? ");
        int searchValue = scanner.nextInt();

        int index = search(array, searchValue);

        if (index != -1) {
            System.out.println("\nFound");
        } else {
            System.out.println("\nNot found");
        }
    }

    private static int search(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }
}