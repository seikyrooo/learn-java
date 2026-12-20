/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author administrator
 */
public class User {
    protected String nama;

    public User(String nama) {
        this.nama = nama;
    }

    public void tampilkanAkses() {
        System.out.println("User umum");
    }

    public void lihatPlaylist(Lagu[] playlist, int jumlahLagu) {
        if (jumlahLagu == 0) {
            System.out.println("Playlist kosong!");
        } else {
            System.out.println();
            System.out.println("=== Playlist ===");
            for (Lagu lagu : playlist) {
                if (lagu != null) {
                    lagu.tampilkanInfo();
                    System.out.println("-------------------");
                }
            }
        }
    }
}
