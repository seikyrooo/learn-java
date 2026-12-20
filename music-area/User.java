import java.util.List;

public abstract class User {
    protected final String nama;

    protected User(String nama) {
        this.nama = nama;
    }

    public abstract void tampilkanAkses();

    public void lihatPlaylist(List<Lagu> playlist) {
        if (playlist.isEmpty()) {
            System.out.println("Playlist kosong!");
            return;
        }

        System.out.println("\n=== Playlist ===");
        for (Lagu lagu : playlist) {
            lagu.tampilkanInfo();
            System.out.println("-------------------");
        }
    }
}
