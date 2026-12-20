
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author administrator
 */
public class PlaylistOOP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            Lagu[] playlist = new Lagu[10];
            
            playlist[0] = new Lagu("Gemilang", "Perunggu", 5.01);
            playlist[1] = new Lagu("Aku Ada Untukmu", "Perunggu", 4.04);
            playlist[2] = new Lagu("Kalibata", "Perunggu", 5.02);
            
            int jumlahLagu = 3;
            
            Admin admin = new Admin("Admin");
            Member user = new Member("User");
            
            int pilihan = 0;
            
            do {
                while (pilihan == 0) {
                    try {
                        System.out.println();
                        System.out.println("=== Music Area ===");
                        System.out.println("1. Login sebagai Admin");
                        System.out.println("2. Login sebagai Member");
                        System.out.println("3. Keluar");
                        System.out.print("Pilih: ");
                        pilihan = input.nextInt();
                    } catch (Exception e) {
                        System.out.println("Pilihan tidak valid!");
                        input.nextLine(); // Clear the invalid input
                        pilihan = 0;
                    }
                }
                input.nextLine();
                // Login dan akses berdasarkan pilihan
                switch (pilihan) {
                    case 1 -> {
                        int pilihanAdmin = 0;
                        do {
                            while (pilihanAdmin == 0) {
                                System.out.println();
                                System.out.println("=== Admin Area ===");
                                admin.tampilkanAkses();
                                System.out.println();
                                System.out.println("1. Tambah Lagu");
                                System.out.println("2. Lihat Playlist");
                                System.out.println("3. Logout");
                                
                                System.out.print("Pilih: ");
                                try {
                                    pilihanAdmin = input.nextInt();
                                } catch (Exception e) {
                                    System.out.println("Pilihan tidak valid!");
                                    input.nextLine(); // Clear the invalid input
                                    pilihanAdmin = 0;
                                }
                            }
                            
                            input.nextLine();
                            // Akses admin berdasarkan pilihan
                            switch (pilihanAdmin) {
                                case 1 -> {
                                    if (jumlahLagu < playlist.length) {
                                        System.out.print("Masukkan judul lagu: ");
                                        String judul = input.nextLine();
                                        System.out.print("Masukkan artis: ");
                                        String artis = input.nextLine();
                                        
                                        Double durasi = 0.0;
                                        while (durasi == 0.0) {
                                            System.out.print("Masukkan durasi (menit): ");
                                            try {
                                                durasi = input.nextDouble();
                                            } catch (Exception e) {
                                                System.out.println("Input durasi tidak valid!");
                                                input.nextLine(); // Clear the invalid input
                                                durasi = 0.0;
                                            }
                                        }
                                        input.nextLine();
                                        
                                        Lagu laguBaru = new Lagu(judul, artis, durasi);
                                        admin.tambahLagu(playlist, laguBaru, jumlahLagu);
                                        jumlahLagu++;
                                    } else {
                                        System.out.println("Playlist penuh!");
                                    }
                                    pilihanAdmin = 0;
                                }
                                case 2 -> {
                                    admin.lihatPlaylist(playlist, jumlahLagu);
                                    pilihanAdmin = 0;
                                }
                            }
                        } while (pilihanAdmin != 3);
                        pilihan = 0;
                        System.out.println("Logout...");
                    }
                    case 2 -> {
                        int pilihanMember = 0;
                        do {
                            while (pilihanMember == 0) {
                                System.out.println();
                                System.out.println("=== Member Area ===");
                                user.tampilkanAkses();
                                System.out.println();
                                System.out.println("1. Cari Lagu");
                                System.out.println("2. Lihat Playlist");
                                System.out.println("3. Logout");
                                System.out.print("Pilih: ");
                                try {
                                    pilihanMember = input.nextInt();
                                } catch (Exception e) {
                                    System.out.println("Pilihan tidak valid!");
                                    input.nextLine(); // Clear the invalid input
                                    pilihanMember = 0;
                                }
                                input.nextLine();
                            }
                            // Akses member berdasarkan pilihan
                            switch (pilihanMember) {
                                case 1 -> {
                                    if (jumlahLagu == 0) {
                                        System.out.println("Playlist kosong!");
                                    } else {
                                        System.out.print("Masukkan judul lagu yang dicari: ");
                                        String cariJudul = input.nextLine();
                                        user.cariLagu(cariJudul, playlist);
                                    }
                                    pilihanMember = 0;
                                }
                                case 2 -> {
                                    user.lihatPlaylist(playlist, jumlahLagu);
                                    pilihanMember = 0;
                                }
                            }
                        } while (pilihanMember != 3);
                        pilihan = 0;
                        System.out.println("Logout...");
                    }
                }
            } while (pilihan != 3);
            
            System.out.println("Keluar...");
        }
    }
}
