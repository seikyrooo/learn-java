/**
 * Class Queue mengelola antrian pelanggan dengan prinsip FIFO.
 * FIFO berarti pelanggan yang masuk pertama akan dilayani pertama.
 */
public class Queue {
    private static final int MAX_SIZE = 5;
    private Node front;
    private Node rear;
    private int size;

    /**
     * Menambahkan pelanggan ke belakang antrian.
     * Mengembalikan false jika antrian sudah penuh.
     */
    public boolean enqueue(Customer customer) {
        if (size >= MAX_SIZE) {
            return false;
        }

        Node newNode = new Node(customer);
        // Jika antrian kosong, node baru menjadi front sekaligus rear.
        if (front == null) {
            front = newNode;
            rear = newNode;
        } else {
            // Jika sudah ada antrian, node baru disambungkan setelah rear.
            rear.next = newNode;
            rear = newNode;
        }

        size++;
        return true;
    }

    /**
     * Mengambil dan menghapus pelanggan paling depan dari antrian.
     */
    public Customer dequeue() {
        if (front == null) {
            return null;
        }

        Customer removed = front.data;
        front = front.next;
        // Jika setelah dequeue antrian kosong, rear juga harus dikosongkan.
        if (front == null) {
            rear = null;
        }
        size--;
        return removed;
    }

    /**
     * Mengecek apakah antrian masih kosong.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Mengecek apakah jumlah pelanggan sudah mencapai minimal lima.
     */
    public boolean hasMinimumFiveCustomers() {
        return size >= 5;
    }

    /**
     * Menampilkan seluruh pelanggan yang sedang berada dalam antrian.
     */
    public void display() {
        if (front == null) {
            System.out.println("Antrian masih kosong.");
            return;
        }

        System.out.println("Antrian Saat Ini:");
        Node current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("Jumlah pelanggan dalam antrian: " + size);
    }
}
