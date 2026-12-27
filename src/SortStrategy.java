public interface SortStrategy {
    String name();
    void sort(City[] a);
    long getComparisons();
}