import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);

    private static final Mahasiswa[] DAFTAR = {
        new Mahasiswa("Andi Pratama", "1001", "Computer Science", 4.0),
        new Mahasiswa("Budi Santoso", "1002", "Computer Science", 3.65),
        new Mahasiswa("Citra Lestari", "1003", "Computer Science", 3.45),
        new Mahasiswa("Dewi Anggraini", "1004", "Information System", 3.0),
        new Mahasiswa("Eko Saputra", "1005", "Data Science", 2.9),
    };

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

                    ===== Layanan Akademik =====
                    1. Lihat Data Mahasiswa
                    2. Update IPK Mahasiswa
                    3. Keluar""");

            switch (tanya("Pilih menu: ")) {
                case "1" -> tampilkanSemua();
                case "2" -> updateIpk();
                case "3" -> {
                    System.out.println("\nTerima kasih telah menggunakan layanan akademik.");
                    return;
                }
                default -> System.out.println("\nPilihan tidak valid. Silakan coba lagi.");
            }
        }
    }

    private static void tampilkanSemua() {
        System.out.println("\n=== Data Mahasiswa ===");
        for (Mahasiswa mahasiswa : DAFTAR) {
            mahasiswa.tampilkanInfo();
            System.out.println();
        }
    }

    private static void updateIpk() {
        String nim = tanya("\nMasukkan NIM mahasiswa yang ingin diupdate: ");
        Mahasiswa mahasiswa = cari(nim);
        if (mahasiswa == null) {
            System.out.println("\nMahasiswa dengan NIM " + nim + " tidak ditemukan.");
            return;
        }

        while (true) {
            try {
                String ipk = tanya("Masukkan IPK baru: ").replace(',', '.');
                mahasiswa.setIpk(Double.parseDouble(ipk));
                break;
            } catch (IllegalArgumentException e) { // bukan angka, atau ditolak setIpk()
                System.out.println("IPK harus angka antara 0 dan 4, misalnya 3.5");
            }
        }

        System.out.println("Data berhasil diperbarui.");
        System.out.println("\n=== Data Mahasiswa ===");
        mahasiswa.tampilkanInfo();
    }

    private static Mahasiswa cari(String nim) {
        for (Mahasiswa mahasiswa : DAFTAR) {
            if (mahasiswa.getNim().equals(nim)) return mahasiswa;
        }
        return null;
    }

    private static String tanya(String pertanyaan) {
        System.out.print(pertanyaan);
        return INPUT.nextLine().trim();
    }
}
