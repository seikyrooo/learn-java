import java.util.ArrayList;
import java.util.Arrays;

public class Comparison {

    public static void main(String[] args) {

        int size = 10000;     // jumlah data
        int repeat = 100;     // pengulangan biar hasil stabil

        int[] arr = new int[size];
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            arr[i] = i;
            list.add(i);
        }

        long start, end;

        // ================= TRAVERSAL =================
        long totalArrTraversal = 0;
        long totalListTraversal = 0;

        for (int i = 0; i < repeat; i++) {
            start = System.nanoTime();
            Arrays.toString(arr);
            end = System.nanoTime();
            totalArrTraversal += (end - start);

            start = System.nanoTime();
            list.toString();
            end = System.nanoTime();
            totalListTraversal += (end - start);
        }

        double timeArrTraversal = (totalArrTraversal / repeat) / 1_000_000.0;
        double timeListTraversal = (totalListTraversal / repeat) / 1_000_000.0;

        // ================= SEARCH =================
        long totalArrSearch = 0;
        long totalListSearch = 0;

        for (int i = 0; i < repeat; i++) {
            start = System.nanoTime();
            ArrayOperations.linearSearch(arr, size - 1);
            end = System.nanoTime();
            totalArrSearch += (end - start);

            start = System.nanoTime();
            list.indexOf(size - 1);
            end = System.nanoTime();
            totalListSearch += (end - start);
        }

        double timeArrSearch = (totalArrSearch / repeat) / 1_000_000.0;
        double timeListSearch = (totalListSearch / repeat) / 1_000_000.0;

        // ================= INSERT =================
        long totalArrInsert = 0;
        long totalListInsert = 0;

        for (int i = 0; i < repeat; i++) {
            start = System.nanoTime();
            ArrayOperations.insert(arr, 9999, size / 2);
            end = System.nanoTime();
            totalArrInsert += (end - start);

            start = System.nanoTime();
            list.add(size / 2, 9999);
            list.remove(size / 2); // balikin kondisi
            end = System.nanoTime();
            totalListInsert += (end - start);
        }

        double timeArrInsert = (totalArrInsert / repeat) / 1_000_000.0;
        double timeListInsert = (totalListInsert / repeat) / 1_000_000.0;

        // ================= DELETE =================
        long totalArrDelete = 0;
        long totalListDelete = 0;

        for (int i = 0; i < repeat; i++) {
            start = System.nanoTime();
            ArrayOperations.delete(arr, size / 2);
            end = System.nanoTime();
            totalArrDelete += (end - start);

            start = System.nanoTime();
            list.remove(size / 2);
            list.add(size / 2, size / 2); // balikin kondisi
            end = System.nanoTime();
            totalListDelete += (end - start);
        }

        double timeArrDelete = (totalArrDelete / repeat) / 1_000_000.0;
        double timeListDelete = (totalListDelete / repeat) / 1_000_000.0;

        // ================= OUTPUT =================
        System.out.println("\n=== PERBANDINGAN WAKTU (ms) ===");
        System.out.println("Operasi\t\tArray\t\tArrayList");
        System.out.println("------------------------------------------------");
        System.out.println("Traversal\t" + timeArrTraversal + "\t\t" + timeListTraversal);
        System.out.println("Search\t\t" + timeArrSearch + "\t\t" + timeListSearch);
        System.out.println("Insert\t\t" + timeArrInsert + "\t\t" + timeListInsert);
        System.out.println("Delete\t\t" + timeArrDelete + "\t\t" + timeListDelete);
    }
}