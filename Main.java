package searchingsortingalgorithm;

import searchingsortingalgorithm.analysis.PerformanceAnalyzer;
import searchingsortingalgorithm.search.BinarySearch;
import searchingsortingalgorithm.search.LinearSearch;
import searchingsortingalgorithm.sort.InsertionSort;
import searchingsortingalgorithm.sort.QuickSort;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            PrintMenu.showMenu();

            if (!scanner.hasNext()) {
                break;
            }
            String choice = scanner.next();

            switch (choice) {
                case "1":
                    LinearSearch.execute(scanner);
                    break;
                case "2":
                    BinarySearch.execute(scanner);
                    break;
                case "3":
                    InsertionSort.execute();
                    break;
                case "4":
                    QuickSort.execute();
                    break;
                case "5":
                    PerformanceAnalyzer.execute();
                    break;
                case "q":
                case "Q":
                case "0":
                    System.out.println("Exiting program. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            if (running) {
                System.out.println();
            }
        }

        scanner.close();
    }
}
