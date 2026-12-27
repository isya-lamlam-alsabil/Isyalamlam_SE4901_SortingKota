public class QuickSort implements SortStrategy {
    private long comparisons;

    public String name() {
        return "Quick Sort";
    }

    public long getComparisons() {
        return comparisons;
    }

    public void sort(City[] a) {
        comparisons = 0;
        quick(a, 0, a.length - 1);
    }

    private void quick(City[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = partition(a, lo, hi);
        quick(a, lo, p - 1);
        quick(a, p + 1, hi);
    }

    private int partition(City[] a, int lo, int hi) {
        String pivot = a[hi].country;
        int i = lo - 1;
        for (int j = lo; j < hi; j++) {
            comparisons++;
            if (a[j].country.compareTo(pivot) <= 0) {
                i++;
                swap(a, i, j);
            }
        }
        swap(a, i + 1, hi);
        return i + 1;
    }

    private void swap(City[] a, int i, int j) {
        City t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}