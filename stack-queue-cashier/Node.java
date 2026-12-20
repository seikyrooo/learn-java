/**
 * Class Node adalah satu simpul untuk struktur queue dan stack.
 * Setiap node menyimpan data pelanggan dan alamat node berikutnya.
 */
public class Node {
    Customer data;
    Node next;

    /**
     * Constructor untuk membuat node baru yang berisi data pelanggan.
     */
    public Node(Customer data) {
        this.data = data;
    }
}
