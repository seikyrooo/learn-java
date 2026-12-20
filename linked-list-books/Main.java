import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final LinkedList BOOKS = new LinkedList();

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

                    ===== SISTEM DATA BUKU =====
                    1. Tambah Buku
                    2. Hapus Buku Terakhir
                    3. Cari Buku
                    4. Lihat Semua Buku
                    5. Keluar""");
            String choice = ask("Pilih menu: ");
            System.out.println();

            switch (choice) {
                case "1" -> addBook();
                case "2" -> removeLastBook();
                case "3" -> findBook();
                case "4" -> BOOKS.displayAll();
                case "5" -> {
                    System.out.println("Program selesai.");
                    return;
                }
                default -> System.out.println("Menu tidak valid.");
            }
        }
    }

    private static void addBook() {
        String code = readNewCode();
        String title = readText("Masukkan Judul: ");
        String author = readText("Masukkan Penulis: ");

        BOOKS.addLast(new Book(code, title, author));
        System.out.println("Data berhasil ditambahkan!");
    }

    private static void removeLastBook() {
        Book removed = BOOKS.removeLast();
        if (removed == null) {
            System.out.println("Tidak ada data untuk dihapus.");
        } else {
            System.out.println("Data buku terakhir berhasil dihapus:");
            System.out.println(removed);
        }
    }

    private static void findBook() {
        Book found = BOOKS.findByCode(readText("Masukkan Kode Buku: "));
        if (found == null) {
            System.out.println("Buku tidak ditemukan.");
        } else {
            System.out.println("Detail buku ditemukan:");
            System.out.println(found);
        }
    }

    private static String readNewCode() {
        while (true) {
            String code = readText("Masukkan Kode Buku: ");
            if (code.length() > 5) {
                System.out.println("Kode buku maksimal 5 karakter.");
            } else if (BOOKS.findByCode(code) != null) {
                System.out.println("Kode " + code + " sudah dipakai.");
            } else {
                return code;
            }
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
