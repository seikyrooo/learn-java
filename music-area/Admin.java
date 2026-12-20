/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author administrator
 */
public class Admin extends User {
    public Admin(String nama) {
        super(nama);
    }

    // polymorphism - method overriding
    @Override
    public void tampilkanAkses() {
        System.out.println("Akses Admin: dapat menambah lagu");
    }

    public void tambahLagu(Lagu[] playlist, Lagu laguBaru, int index) {
        playlist[index] = laguBaru;
        System.out.println("Lagu" + laguBaru.getJudul() + " ditambahkan ke playlist.");
    }
}
