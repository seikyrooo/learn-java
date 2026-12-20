import java.util.Arrays;

public class ArrayOperations {

    // Method untuk menampilkan isi array (Traversal)
    public static void traverse(int[] arr) {
        System.out.println("Array Traversal: " + Arrays.toString(arr));
    }

    // Method untuk mencari nilai menggunakan Linear Search
    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            // Jika nilai ditemukan, kembalikan index
            if (arr[i] == key) return i;
        }
        // Jika tidak ditemukan
        return -1;
    }

    // Method untuk mencari nilai menggunakan Binary Search (array harus terurut)
    public static int binarySearch(int[] arr, int key) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == key) return mid;
            else if (arr[mid] < key) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    // Method untuk menyisipkan nilai ke dalam array
    public static int[] insert(int[] arr, int value, int index) {
        int[] newArr = new int[arr.length + 1];

        // Menyalin elemen sebelum index
        System.arraycopy(arr, 0, newArr, 0, index);

        // Menambahkan nilai baru
        newArr[index] = value;

        // Menyalin sisa elemen setelah index
        System.arraycopy(arr, index, newArr, index + 1, arr.length - index);

        return newArr;
    }

    // Method untuk menghapus elemen dari array berdasarkan index
    public static int[] delete(int[] arr, int index) {
        int[] newArr = new int[arr.length - 1];

        // Menyalin elemen sebelum index
        System.arraycopy(arr, 0, newArr, 0, index);

        // Menyalin elemen setelah index (melewati elemen yang dihapus)
        System.arraycopy(arr, index + 1, newArr, index, arr.length - index - 1);

        return newArr;
    }
}