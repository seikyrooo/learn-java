import java.util.List;

public class Admin extends User {
    public Admin(String nama) {
        super(nama);
    }

    @Override
    public void tampilkanAkses() {
        System.out.println("Akses " + nama + ": menambah lagu dan melihat playlist");
    }

    public void tambahLagu(List<Lagu> playlist, Lagu lagu) {
        playlist.add(lagu);
        System.out.println("Lagu " + lagu.judul() + " ditambahkan ke playlist.");
    }
}
