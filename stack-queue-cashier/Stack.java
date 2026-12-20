/**
 * Class Stack menyimpan riwayat transaksi dengan prinsip LIFO.
 * LIFO berarti transaksi terakhir akan berada di posisi paling atas.
 */
public class Stack {
    private Node top;
    private int size;

    /**
     * Menambahkan pelanggan yang sudah dilayani ke bagian atas stack.
     */
    public void push(Customer customer) {
        Node newNode = new Node(customer);
        // Node baru menunjuk ke top lama, lalu menjadi top baru.
        newNode.next = top;
        top = newNode;
        size++;
    }

    /**
     * Mengecek apakah stack riwayat transaksi masih kosong.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Menampilkan riwayat transaksi dari yang terbaru sampai terlama.
     */
    public void display() {
        if (top == null) {
            System.out.println("Riwayat transaksi masih kosong.");
            return;
        }

        System.out.println("Riwayat Transaksi (Terbaru ke Terlama):");
        Node current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
