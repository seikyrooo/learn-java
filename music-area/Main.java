import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);

    private static final List<Lagu> PLAYLIST = new ArrayList<>(List.of(
            new Lagu("Gemilang", "Perunggu", 5 * 60 + 1),
            new Lagu("Aku Ada Untukmu", "Perunggu", 4 * 60 + 4),
            new Lagu("Kalibata, 2012", "Perunggu", 5 * 60 + 2)));

    private static final Admin ADMIN = new Admin("Admin");
    private static final Member MEMBER = new Member("Member");

    public static void main(String[] args) {
        try {
            login();
        } catch (NoSuchElementException e) {
            System.out.println(); // input habis, misalnya karena Ctrl+D
        }
    }

    private static void login() {
        while (true) {
            System.out.println("""

                    === Music Area ===
                    1. Login sebagai Admin
                    2. Login sebagai Member
                    3. Keluar""");

            switch (tanya("Pilih: ")) {
                case "1" -> areaAdmin();
                case "2" -> areaMember();
                case "3" -> {
                    System.out.println("Keluar...");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void areaAdmin() {
        while (true) {
            System.out.println("\n=== Admin Area ===");
            ADMIN.tampilkanAkses();
            System.out.println("""

                    1. Tambah Lagu
                    2. Lihat Playlist
                    3. Logout""");

            switch (tanya("Pilih: ")) {
                case "1" -> ADMIN.tambahLagu(PLAYLIST, bacaLagu());
                case "2" -> ADMIN.lihatPlaylist(PLAYLIST);
                case "3" -> {
                    System.out.println("Logout...");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void areaMember() {
        while (true) {
            System.out.println("\n=== Member Area ===");
            MEMBER.tampilkanAkses();
            System.out.println("""

                    1. Cari Lagu
                    2. Lihat Playlist
                    3. Logout""");

            switch (tanya("Pilih: ")) {
                case "1" -> MEMBER.cariLagu(PLAYLIST, bacaTeks("Masukkan judul lagu yang dicari: "));
                case "2" -> MEMBER.lihatPlaylist(PLAYLIST);
                case "3" -> {
                    System.out.println("Logout...");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static Lagu bacaLagu() {
        String judul = bacaTeks("Masukkan judul lagu: ");
        String artis = bacaTeks("Masukkan artis: ");
        return new Lagu(judul, artis, bacaDurasi());
    }

    private static int bacaDurasi() {
        while (true) {
            String durasi = tanya("Masukkan durasi (menit:detik, misalnya 3:45): ");
            if (durasi.matches("\\d{1,3}:[0-5]\\d")) {
                String[] bagian = durasi.split(":");
                int detik = Integer.parseInt(bagian[0]) * 60 + Integer.parseInt(bagian[1]);
                if (detik > 0) return detik;
            }
            System.out.println("Durasi tidak valid!");
        }
    }

    private static String bacaTeks(String pertanyaan) {
        while (true) {
            String teks = tanya(pertanyaan);
            if (!teks.isEmpty()) return teks;
            System.out.println("Tidak boleh kosong!");
        }
    }

    private static String tanya(String pertanyaan) {
        System.out.print(pertanyaan);
        return INPUT.nextLine().trim();
    }
}
