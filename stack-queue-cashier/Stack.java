// LIFO: transaksi yang terakhir masuk berada paling atas.
public class Stack {
    private Node top;

    public void push(Customer customer) {
        Node newNode = new Node(customer);
        newNode.next = top;
        top = newNode;
    }

    public void display() {
        if (top == null) {
            System.out.println("Riwayat transaksi masih kosong.");
            return;
        }

        System.out.println("Riwayat Transaksi (Terbaru ke Terlama):");
        for (Node current = top; current != null; current = current.next) {
            System.out.println(current.data);
        }
    }
}
