// FIFO: pelanggan yang masuk lebih dulu dilayani lebih dulu.
public class Queue {
    private static final int MAX_SIZE = 5;

    private Node front;
    private Node rear;
    private int size;

    public boolean isFull() {
        return size == MAX_SIZE;
    }

    public void enqueue(Customer customer) {
        if (isFull()) throw new IllegalStateException("Antrian penuh");

        Node newNode = new Node(customer);
        if (front == null) {
            front = newNode;
        } else {
            rear.next = newNode;
        }
        rear = newNode;
        size++;
    }

    public Customer dequeue() {
        if (front == null) return null;

        Customer removed = front.data;
        front = front.next;
        if (front == null) rear = null; // yang keluar adalah pelanggan terakhir
        size--;
        return removed;
    }

    public void display() {
        if (front == null) {
            System.out.println("Antrian masih kosong.");
            return;
        }

        System.out.println("Antrian Saat Ini:");
        for (Node current = front; current != null; current = current.next) {
            System.out.println(current.data);
        }
        System.out.println("Jumlah pelanggan dalam antrian: " + size);
    }
}
