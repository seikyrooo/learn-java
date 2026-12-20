/**
 * Class LinkedList mengelola kumpulan data buku menggunakan struktur linked list.
 */
public class LinkedList {
    private Node head;
    private Node tail;
    private int size;

    /**
     * Menambahkan buku baru ke bagian akhir linked list.
     */
    public void addLast(Book book) {
        Node newNode = new Node(book);

        // Jika list masih kosong, node baru menjadi head sekaligus tail.
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            // Jika sudah ada data, hubungkan tail lama ke node baru.
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    /**
     * Menghapus dan mengembalikan buku terakhir dari linked list.
     */
    public Book removeLast() {
        if (head == null) {
            return null;
        }

        // Jika hanya ada satu data, head dan tail dikosongkan.
        if (head == tail) {
            Book removedBook = head.data;
            head = null;
            tail = null;
            size--;
            return removedBook;
        }

        // Mencari node sebelum tail agar tail lama bisa dilepas.
        Node current = head;
        while (current.next != tail) {
            current = current.next;
        }

        Book removedBook = tail.data;
        current.next = null;
        tail = current;
        size--;
        return removedBook;
    }

    /**
     * Mencari buku berdasarkan kode buku.
     */
    public Book findByCode(String code) {
        Node current = head;

        // Menelusuri node satu per satu dari head sampai akhir list.
        while (current != null) {
            if (current.data.getCode().equalsIgnoreCase(code)) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    /**
     * Menampilkan semua buku yang tersimpan di linked list.
     */
    public void displayAll() {
        if (head == null) {
            System.out.println("Daftar buku masih kosong.");
            return;
        }

        Node current = head;
        System.out.println("Daftar Buku:");
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("Total Buku: " + size);
    }

    /**
     * Mengembalikan jumlah buku yang ada di linked list.
     */
    public int size() {
        return size;
    }
}
