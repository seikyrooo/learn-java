public class LinkedList {
    private Node head;
    private Node tail;
    private int size;

    public void addLast(Book book) {
        Node newNode = new Node(book);
        if (head == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
        size++;
    }

    public Book removeLast() {
        if (head == null) return null;

        Book removed = tail.data;
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            // Node hanya tahu node berikutnya, jadi node sebelum tail dicari dari depan.
            Node current = head;
            while (current.next != tail) current = current.next;
            current.next = null;
            tail = current;
        }
        size--;
        return removed;
    }

    public Book findByCode(String code) {
        for (Node current = head; current != null; current = current.next) {
            if (current.data.code().equalsIgnoreCase(code)) return current.data;
        }
        return null;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("Daftar buku masih kosong.");
            return;
        }

        System.out.println("Daftar Buku:");
        for (Node current = head; current != null; current = current.next) {
            System.out.println(current.data);
        }
        System.out.println("Total Buku: " + size);
    }
}
