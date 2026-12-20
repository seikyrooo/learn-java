/**
 * Class Node adalah satu simpul pada linked list.
 * Setiap node menyimpan data buku dan alamat node berikutnya.
 */
public class Node {
    Book data;
    Node next;

    /**
     * Constructor untuk membuat node baru yang berisi data buku.
     */
    public Node(Book data) {
        this.data = data;
    }
}
