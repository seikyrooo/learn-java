import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final Queue QUEUE = new Queue();
    private static final Stack HISTORY = new Stack();
    private static int lastNumber = 0;

    public static void main(String[] args) {
        try {
            menu();
        } catch (NoSuchElementException e) {
            System.out.println(); // input habis, misalnya karena Ctrl+D
        }
    }

    private static void menu() {
        while (true) {
            System.out.println("""

                    === SISTEM KASIR TOKO ===
                    1. Tambah Antrian
                    2. Layani Pelanggan
                    3. Tampilkan Antrian
                    4. Lihat Riwayat Transaksi
                    5. Keluar""");
            String choice = ask("Pilih menu: ");
            System.out.println();

            switch (choice) {
                case "1" -> addCustomer();
                case "2" -> serveCustomer();
                case "3" -> QUEUE.display();
                case "4" -> HISTORY.display();
                case "5" -> {
                    System.out.println("Program selesai.");
                    return;
                }
                default -> System.out.println("Menu tidak valid.");
            }
        }
    }

    private static void addCustomer() {
        if (QUEUE.isFull()) {
            System.out.println("Antrian penuh. Layani pelanggan dulu.");
            return;
        }

        String name = readText("Masukkan Nama Pelanggan: ");
        long total = readRupiah("Masukkan Total Belanja: ");
        String number = String.format("A%03d", ++lastNumber);

        QUEUE.enqueue(new Customer(number, name, total));
        System.out.println(name + " masuk antrian dengan nomor " + number + ".");
    }

    private static void serveCustomer() {
        Customer customer = QUEUE.dequeue();
        if (customer == null) {
            System.out.println("Tidak ada pelanggan dalam antrian.");
            return;
        }

        System.out.println("Melayani pelanggan " + customer.queueNumber() + " (" + customer.name() + ")");
        HISTORY.push(customer);
        System.out.println("Transaksi disimpan ke riwayat.");
    }

    // Menerima 125000 dan 125.000.
    private static long readRupiah(String prompt) {
        while (true) {
            String input = ask(prompt);
            if (input.matches("[1-9]\\d{0,11}|[1-9]\\d{0,2}(\\.\\d{3}){1,3}")) {
                return Long.parseLong(input.replace(".", ""));
            }
            System.out.println("Tulis jumlahnya dalam rupiah, misalnya 125000.");
        }
    }

    private static String readText(String prompt) {
        while (true) {
            String text = ask(prompt);
            if (!text.isEmpty()) return text;
            System.out.println("Input tidak boleh kosong.");
        }
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return INPUT.nextLine().trim();
    }
}
