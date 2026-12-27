public class SelectionSort implements SortStrategy {
    private long comparisons;

    public String name() {
        return "Selection Sort";
    }

    public long getComparisons() {
        return comparisons;
    }

    public void sort(City[] a) {
        comparisons = 0;
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (a[j].country.compareTo(a[min].country) < 0) {
                    min = j;
                }
            }
            if (min != i) {
                City t = a[i];
                a[i] = a[min];
                a[min] = t;
            }
        }
    }
}