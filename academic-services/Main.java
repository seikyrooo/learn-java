/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import java.util.Scanner;

/**
 *
 * @author administrator
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // Membuat objek Scanner untuk input dari pengguna
        Scanner input = new Scanner(System.in);

        // Membuat array untuk menyimpan data mahasiswa
        Mahasiswa[] daftarMahasiswa = new Mahasiswa[5];
        daftarMahasiswa[0] = new Mahasiswa("Andi Pratama", "1001", "Computer Science", 4.0);
        daftarMahasiswa[1] = new Mahasiswa("Budi Santoso", "1002", "Computer Science", 3.65);
        daftarMahasiswa[2] = new Mahasiswa("Citra Lestari", "1003", "Computer Science", 3.45);
        daftarMahasiswa[3] = new Mahasiswa("Dewi Anggraini", "1004", "Information System", 3.0);
        daftarMahasiswa[4] = new Mahasiswa("Eko Saputra", "1005", "Data Science", 2.9);

        // Menampilkan menu layanan akademik
        int pilihan;
        do { 
            System.out.println();
            System.out.println("===== Layanan Akademik ===");
            System.out.println("1. Lihat Data Mahasiswa");
            System.out.println("2. Update IPK Mahasiswa");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine(); // membersihkan buffer

            switch (pilihan) {
                // Menu Menampilkan data mahasiswa
                case 1:
                    System.out.println();
                    System.out.println("=== Data Mahasiswa ===");

                    // 
                    for (int i = 0; i < daftarMahasiswa.length; i++) {
                        daftarMahasiswa[i].tampikanInfo();
                        System.out.println();
                    }
                    break;
                // Menu Update IPK mahasiswa berdasarkan NIM
                case 2:
                    System.out.println();
                    System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
                    String nim = input.nextLine();
                    boolean ditemukan = false;

                    // Mencari mahasiswa berdasarkan NIM
                    for (int i = 0; i < daftarMahasiswa.length; i++) {
                        if (daftarMahasiswa[i].getNim().equals(nim)) {
                            System.out.print("Masukkan IPK baru: ");
                            double ipkBaru = input.nextDouble();

                            // Update IPK mahasiswa
                            daftarMahasiswa[i].setIpk(ipkBaru);
                            System.out.println("Data berhasil diperbarui.");
                            System.out.println();
                            System.out.println("=== Data Mahasiswa ===");
                            daftarMahasiswa[i].tampikanInfo();

                            ditemukan = true;
                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println();
                        System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
                    }
                    break;

                case 3:
                    System.out.println();
                    System.out.println("Terima kasih telah menggunakan layanan akademik.");
                    break;

                default:
                    System.out.println();
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }

        } while (pilihan != 3);

        // Menutup Scanner
        input.close();
    }

}
