import java.io.IOException;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final SortStrategy[] ALGORITHMS = { new SelectionSort() };
    private static final SortStrategy[] ALGORITHMS = { new SelectionSort(), new QuickSort() };
    private static City[] all;

    public static void main(String[] args) throws IOException {
        all = CsvLoader.load("data/worldcities.csv");
        while (true) {
            System.out.println();
            System.out.println("=== Pengurutan Kota Berdasarkan Negara ===");
            System.out.println("Dataset: " + all.length + " kota");
            System.out.println("1. Urutkan data");
            System.out.println("2. Jalankan pengujian (6 ukuran data)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            String choice = in.nextLine().trim();
            if (choice.equals("1")) {
                runSort();
            } else if (choice.equals("2")) {
                Benchmark.run(all);
            } else if (choice.equals("0")) {
                break;
            } else {
                System.out.println("Pilihan tidak valid");
            }
        }
    }

    private static void runSort() {
        SortStrategy strategy = chooseAlgorithm();
        if (strategy == null) return;
        int n = readSize();
        if (n < 0) return;

        City[] data = sample(n);
        long start = System.nanoTime();
        strategy.sort(data);
        double micros = (System.nanoTime() - start) / 1000.0;

        System.out.println();
        System.out.println("Algoritma    : " + strategy.name());
        System.out.println("Jumlah data  : " + n);
        System.out.println(String.format(Locale.US, "Waktu        : %.2f µs (%.3f ms)", micros, micros / 1000.0));
        System.out.println("Perbandingan : " + strategy.getComparisons());
        System.out.println("Terurut      : " + isSorted(data));
        System.out.println("10 data pertama:");
        for (int i = 0; i < Math.min(10, n); i++) {
            System.out.println("  " + data[i]);
        }
    }

    private static SortStrategy chooseAlgorithm() {
        System.out.println("Pilih algoritma:");
        for (int i = 0; i < ALGORITHMS.length; i++) {
            System.out.println((i + 1) + ". " + ALGORITHMS[i].name());
        }
        System.out.print("Pilih: ");
        try {
            int idx = Integer.parseInt(in.nextLine().trim()) - 1;
            if (idx >= 0 && idx < ALGORITHMS.length) return ALGORITHMS[idx];
        } catch (NumberFormatException e) {
        }
        System.out.println("Pilihan tidak valid");
        return null;
    }

    private static int readSize() {
        System.out.print("Jumlah data (1-" + all.length + "): ");
        try {
            int n = Integer.parseInt(in.nextLine().trim());
            if (n >= 1 && n <= all.length) return n;
        } catch (NumberFormatException e) {
        }
        System.out.println("Jumlah data tidak valid");
        return -1;
    }

    private static City[] sample(int n) {
        City[] copy = all.clone();
        Random rnd = new Random(42);
        for (int i = 0; i < n; i++) {
            int j = i + rnd.nextInt(copy.length - i);
            City t = copy[i];
            copy[i] = copy[j];
            copy[j] = t;
        }
        City[] result = new City[n];
        System.arraycopy(copy, 0, result, 0, n);
        return result;
    }

    private static boolean isSorted(City[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1].country.compareTo(a[i].country) > 0) return false;
        }
        return true;
    }
}