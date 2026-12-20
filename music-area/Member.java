import java.util.List;

public class Member extends User {
    public Member(String nama) {
        super(nama);
    }

    @Override
    public void tampilkanAkses() {
        System.out.println("Akses " + nama + ": mencari lagu dan melihat playlist");
    }

    // Daftar lagunya sama dengan User, ditambah ringkasan durasi di bawahnya.
    @Override
    public void lihatPlaylist(List<Lagu> playlist) {
        super.lihatPlaylist(playlist);
        if (playlist.isEmpty()) return;

        int total = 0;
        for (Lagu lagu : playlist) total += lagu.detik();
        System.out.println("Total durasi: " + Lagu.formatDurasi(total));
        System.out.println("Rata-rata durasi: " + Lagu.formatDurasi(total / playlist.size()));
    }

    public void cariLagu(List<Lagu> playlist, String judul) {
        int ditemukan = 0;
        for (Lagu lagu : playlist) {
            if (lagu.judul().toLowerCase().contains(judul.toLowerCase())) {
                lagu.tampilkanInfo();
                ditemukan++;
            }
        }
        System.out.println(ditemukan == 0 ? "Lagu tidak ditemukan." : "Total lagu ditemukan: " + ditemukan);
    }
}
