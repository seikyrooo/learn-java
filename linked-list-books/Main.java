import java.util.Scanner;

/**
 * Class Main menjalankan menu utama untuk program data buku.
 */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * Method utama program. Menu akan terus ditampilkan sampai user memilih keluar.
     */
    public static void main(String[] args) {
        LinkedList books = new LinkedList();
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Pilih menu: ");
            System.out.println();

            switch (choice) {
                case 1 -> addBook(books);
                case 2 -> removeBook(books);
                case 3 -> findBook(books);
                case 4 -> books.displayAll();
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
     * Menampilkan daftar menu program data buku.
     */
    private static void showMenu() {
        System.out.println("===== SISTEM DATA BUKU =====");
        System.out.println("1. Tambah Buku");
        System.out.println("2. Hapus Buku");
        System.out.println("3. Cari Buku");
        System.out.println("4. Lihat Semua Buku");
        System.out.println("5. Keluar");
    }

    /**
     * Membaca input data buku dari user lalu menambahkannya ke linked list.
     */
    private static void addBook(LinkedList books) {
        String code = readRequired("Masukkan Kode Buku: ");
        while (code.length() > 5) {
            System.out.println("Kode buku maksimal 5 karakter.");
            code = readRequired("Masukkan Kode Buku: ");
        }

        String title = readRequired("Masukkan Judul: ");
        String author = readRequired("Masukkan Penulis: ");

        books.addLast(new Book(code, title, author));
        System.out.println("Data berhasil ditambahkan!");
        if (books.size() < 5) {
            System.out.println("Catatan: data buku saat ini masih kurang dari 5.");
        }
    }

    /**
     * Menghapus buku terakhir yang tersimpan di linked list.
     */
    private static void removeBook(LinkedList books) {
        Book removedBook = books.removeLast();
        if (removedBook == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        System.out.println("Data buku terakhir berhasil dihapus:");
        System.out.println(removedBook);
    }

    /**
     * Mencari buku berdasarkan kode yang dimasukkan user.
     */
    private static void findBook(LinkedList books) {
        String code = readRequired("Masukkan Kode Buku: ");
        Book foundBook = books.findByCode(code);

        if (foundBook == null) {
            System.out.println("Buku tidak ditemukan.");
            return;
        }

        System.out.println("Detail buku ditemukan:");
        System.out.println(foundBook);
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
