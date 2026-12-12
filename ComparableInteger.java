package searchingsortingalgorithm.util;

public class ComparableInteger implements Comparable<ComparableInteger> {
    private final long value;
    private static long comparisonCount = 0;

    public ComparableInteger(long value) {
        this.value = value;
    }

    @Override
    public int compareTo(ComparableInteger other) {
        comparisonCount++;
        return Long.compare(this.value, other.value);
    }

    public static long getComparisons() {
        return comparisonCount;
    }

    public static void resetComparisons() {
        comparisonCount = 0;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
