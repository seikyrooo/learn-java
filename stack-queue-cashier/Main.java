import java.util.Scanner;

/**
 * Class Main menjalankan menu utama untuk program antrian kasir.
 */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * Method utama program. Menu akan terus berjalan sampai user memilih keluar.
     */
    public static void main(String[] args) {
        Queue queue = new Queue();
        Stack stack = new Stack();
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Pilih menu: ");
            System.out.println();

            switch (choice) {
                case 1 -> addQueue(queue);
                case 2 -> serveCustomer(queue, stack);
                case 3 -> queue.display();
                case 4 -> stack.display();
                case 5 -> {
                    running = false;
                    System.out.println("Program selesai.");
                }
                default -> System.out.println("Menu tidak valid.");
            }

            System.out.println();
        }
    }

    /**
     * Menampilkan daftar menu program kasir.
     */
    private static void showMenu() {
        System.out.println("=== SISTEM KASIR TOKO ===");
        System.out.println("1. Tambah Antrian");
        System.out.println("2. Layani Pelanggan");
        System.out.println("3. Tampilkan Antrian");
        System.out.println("4. Lihat Riwayat Transaksi");
        System.out.println("5. Keluar");
    }

    /**
     * Membaca data pelanggan dari user lalu memasukkannya ke queue.
     */
    private static void addQueue(Queue queue) {
        String queueNumber = readRequired("Masukkan Nomor Antrian: ");
        String name = readRequired("Masukkan Nama Pelanggan: ");
        double totalBelanja = readDouble("Masukkan Total Belanja: ");

        Customer customer = new Customer(queueNumber, name, totalBelanja);
        if (!queue.enqueue(customer)) {
            System.out.println("Antrian penuh. Maksimal 5 pelanggan.");
            return;
        }

        System.out.println("Data pelanggan ditambahkan ke antrian!");
        if (!queue.hasMinimumFiveCustomers()) {
            System.out.println("Catatan: jumlah pelanggan saat ini masih kurang dari 5.");
        }
    }

    /**
     * Melayani pelanggan paling depan, lalu menyimpan transaksinya ke stack.
     */
    private static void serveCustomer(Queue queue, Stack stack) {
        Customer servedCustomer = queue.dequeue();
        if (servedCustomer == null) {
            System.out.println("Tidak ada pelanggan dalam antrian.");
            return;
        }

        System.out.println("Melayani pelanggan " + servedCustomer.getQueueNumber() + " (" + servedCustomer.getName() + ")");
        stack.push(servedCustomer);
        System.out.println("Transaksi disimpan ke riwayat.");
    }

    /**
     * Membaca input angka bertipe int dan mengulang jika input tidak valid.
     */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    /**
     * Membaca input angka bertipe double dan mengulang jika input tidak valid.
     */
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException exception) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    /**
     * Membaca input teks dan memastikan input tidak kosong.
     */
    private static String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input tidak boleh kosong.");
        }
    }
}
