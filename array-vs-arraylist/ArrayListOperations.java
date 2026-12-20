import java.util.ArrayList;
import java.util.Collections;

public class ArrayListOperations {

    // Method untuk menampilkan isi ArrayList
    public static void traverse(ArrayList<Integer> list) {
        System.out.println("ArrayList Traversal: " + list);
    }

    // Method untuk menambahkan elemen
    public static void add(ArrayList<Integer> list, int value) {
        list.add(value);
    }

    // Method untuk menghapus elemen berdasarkan nilai
    public static void remove(ArrayList<Integer> list, int value) {
        list.remove(Integer.valueOf(value));
    }

    // Method untuk mencari elemen
    public static int search(ArrayList<Integer> list, int key) {
        return list.indexOf(key);
    }

    // Method untuk mengurutkan ArrayList
    public static void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }
}