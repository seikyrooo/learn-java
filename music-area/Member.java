/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author administrator
 */
public class Member extends User {
    public Member(String nama) {
        super(nama);
    }
    
    // polymorphism - method overriding
    @Override
    public void tampilkanAkses() {
        System.out.println("Akses Member: dapat melihat playlist");
    }
    
    @Override
    public void lihatPlaylist(Lagu[] playlist, int jumlahLagu) {

        if (jumlahLagu == 0) {
            System.out.println("Playlist kosong!");
        } else {
            Double totalDurasi = 0.0;
            for (int i = 0; i < jumlahLagu; i++) {
                totalDurasi += playlist[i].getDurasi();
            }
            Double rataRataDurasi = (double) (totalDurasi / jumlahLagu);
            
            System.out.println();
            System.out.println("=== Playlist ===");
            System.out.println("Total durasi: " + totalDurasi + " Menit");
            System.out.println("Rata-rata durasi: " + rataRataDurasi + " Menit");
            System.out.println();

            for (Lagu lagu : playlist) {
                if (lagu != null) {
                    lagu.tampilkanInfo();
                    System.out.println("-------------------");
                }
            }
        }
    }

    public void cariLagu(String cariJudul,Lagu[] playlist) {
        int laguDitemukan = 0;
        for (Lagu lagu : playlist) {
            if (lagu != null && lagu.getJudul().toLowerCase().contains(cariJudul.toLowerCase())) {
                lagu.tampilkanInfo();
                laguDitemukan++;
            }
        }
        if (laguDitemukan == 0) {
            System.out.println("Lagu tidak ditemukan.");
        } else {
            System.out.println("Total lagu ditemukan: " + laguDitemukan);
        }
    }

}
