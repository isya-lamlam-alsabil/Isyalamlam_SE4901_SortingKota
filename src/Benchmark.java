import java.util.Locale;
import java.util.Random;

public class Benchmark {
    private static final int[] SIZES = {100, 200, 400, 600, 800, 1000};
    private static final String[] SCENARIOS = {"Best", "Average", "Worst"};
    private static final int WARMUP = 20;
    private static final int RUNS = 10;

    public static void run(City[] all) {
        City[] shuffled = all.clone();
        shuffle(shuffled);
        SortStrategy[] algos = { new SelectionSort(), new QuickSort() };

        System.out.println(String.format("%-15s %-8s %6s %12s %14s",
                "Algoritma", "Skenario", "n", "Waktu (us)", "Perbandingan"));
        for (int n : SIZES) {
            City[] base = new City[n];
            System.arraycopy(shuffled, 0, base, 0, n);
            for (String scenario : SCENARIOS) {
                City[] data = arrange(base, scenario);
                for (SortStrategy s : algos) {
                    double micros = measure(s, data);
                    System.out.println(String.format(Locale.US, "%-15s %-8s %6d %12.2f %14d",
                            s.name(), scenario, n, micros, s.getComparisons()));
                }
            }
            System.out.println();
        }
    }

    private static City[] arrange(City[] base, String scenario) {
        City[] a = base.clone();
        if (scenario.equals("Average")) return a;
        new QuickSort().sort(a);
        if (scenario.equals("Best")) arrangeBest(a, 0, a.length - 1);
        return a;
    }

    private static void arrangeBest(City[] a, int lo, int hi) {
        if (lo >= hi) return;
        int mid = pivotIndex(a, lo, hi);
        arrangeBest(a, lo, mid - 1);
        arrangeBest(a, mid + 1, hi);
        City t = a[mid];
        a[mid] = a[hi];
        a[hi] = t;
    }

    private static int pivotIndex(City[] a, int lo, int hi) {
        int mid = (lo + hi) / 2;
        String key = a[mid].country;
        int end = mid;
        while (end < hi && a[end + 1].country.equals(key)) end++;
        int start = mid;
        while (start > lo && a[start - 1].country.equals(key)) start--;
        int before = start - 1;
        if (before < lo) return end;
        int imbalanceEnd = Math.abs((end - lo) - (hi - end));
        int imbalanceBefore = Math.abs((before - lo) - (hi - before));
        return imbalanceEnd <= imbalanceBefore ? end : before;
    }

    private static double measure(SortStrategy s, City[] data) {
        for (int i = 0; i < WARMUP; i++) {
            s.sort(data.clone());
        }
        long total = 0;
        City[] copy = null;
        for (int i = 0; i < RUNS; i++) {
            copy = data.clone();
            long start = System.nanoTime();
            s.sort(copy);
            total += System.nanoTime() - start;
        }
        if (!isSorted(copy)) throw new IllegalStateException(s.name() + " menghasilkan data tidak terurut");
        return total / (double) RUNS / 1000.0;
    }

    private static boolean isSorted(City[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1].country.compareTo(a[i].country) > 0) return false;
        }
        return true;
    }

    private static void shuffle(City[] a) {
        Random r = new Random(42);
        for (int i = a.length - 1; i > 0; i--) {
            int j = r.nextInt(i + 1);
            City t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
    }
}