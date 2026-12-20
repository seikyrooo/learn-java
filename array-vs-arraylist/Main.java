import java.util.ArrayList;
import java.util.function.IntConsumer;

public class Main {
    private static final int SIZE = 10_000;
    private static final int MIDDLE = SIZE / 2;
    private static final int OPERATIONS = 1_000; // operasi dalam satu putaran
    private static final int WARMUP = 20;        // putaran awal, saat JIT masih mengompilasi kodenya
    private static final int ROUNDS = 50;        // putaran yang dihitung

    private static final ArrayList<Integer> list = new ArrayList<>();
    private static int[] arr = new int[SIZE];
    private static long result; // dipakai supaya JIT tidak membuang operasi yang hasilnya menganggur

    public static void main(String[] args) {
        for (int i = 0; i < SIZE; i++) {
            arr[i] = i;
            list.add(i);
        }

        System.out.printf("Rata-rata per operasi pada %d elemen, dalam nanodetik%n%n", SIZE);
        System.out.printf("%-14s %9s %9s%n", "Operasi", "Array", "ArrayList");

        printRow("Traversal",
                time(i -> result += ArrayOperations.traverse(arr)),
                time(i -> result += ArrayListOperations.traverse(list)));

        // i * 10 membuat nilai yang dicari tersebar dari awal sampai akhir.
        printRow("Linear search",
                time(i -> result += ArrayOperations.linearSearch(arr, i * 10)),
                time(i -> result += ArrayListOperations.linearSearch(list, i * 10)));
        printRow("Binary search",
                time(i -> result += ArrayOperations.binarySearch(arr, i * 10)),
                time(i -> result += ArrayListOperations.binarySearch(list, i * 10)));

        printRow("Insert",
                time(i -> arr = ArrayOperations.insert(arr, i, MIDDLE),
                     i -> arr = ArrayOperations.delete(arr, MIDDLE)),
                time(i -> ArrayListOperations.insert(list, i, MIDDLE),
                     i -> ArrayListOperations.delete(list, MIDDLE)));
        printRow("Delete",
                time(i -> arr = ArrayOperations.delete(arr, MIDDLE),
                     i -> arr = ArrayOperations.insert(arr, i, MIDDLE)),
                time(i -> ArrayListOperations.delete(list, MIDDLE),
                     i -> ArrayListOperations.insert(list, i, MIDDLE)));
    }

    private static double time(IntConsumer operation) {
        return time(operation, i -> { });
    }

    // undo mengembalikan jumlah elemen seperti semula dan tidak ikut diukur.
    private static double time(IntConsumer operation, IntConsumer undo) {
        long total = 0;
        for (int round = -WARMUP; round < ROUNDS; round++) {
            long start = System.nanoTime();
            for (int i = 0; i < OPERATIONS; i++) operation.accept(i);
            if (round >= 0) total += System.nanoTime() - start;

            for (int i = 0; i < OPERATIONS; i++) undo.accept(i);
        }
        return (double) total / ROUNDS / OPERATIONS;
    }

    private static void printRow(String name, double array, double arrayList) {
        System.out.printf("%-14s %9.0f %9.0f%n", name, array, arrayList);
    }
}
