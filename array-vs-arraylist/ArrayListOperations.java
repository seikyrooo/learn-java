import java.util.ArrayList;
import java.util.Collections;

public class ArrayListOperations {

    public static long traverse(ArrayList<Integer> list) {
        long sum = 0;
        for (int value : list) sum += value;
        return sum;
    }

    public static int linearSearch(ArrayList<Integer> list, int key) {
        return list.indexOf(key);
    }

    // ArrayList harus sudah terurut.
    public static int binarySearch(ArrayList<Integer> list, int key) {
        return Collections.binarySearch(list, key);
    }

    public static void insert(ArrayList<Integer> list, int value, int index) {
        list.add(index, value);
    }

    // remove(int) menghapus berdasarkan posisi, remove(Object) berdasarkan nilai.
    public static void delete(ArrayList<Integer> list, int index) {
        list.remove(index);
    }
}
