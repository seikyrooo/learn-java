public class Mahasiswa {
    private static final double IPK_LULUS = 3.00;

    private final String nama;
    private final String nim;
    private final String jurusan;
    private double ipk;

    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        setIpk(ipk);
    }

    public String getNim() {
        return nim;
    }

    public final void setIpk(double ipk) {
        if (!(ipk >= 0 && ipk <= 4)) { // bentuk ini juga menolak NaN
            throw new IllegalArgumentException("IPK harus antara 0 dan 4");
        }
        this.ipk = ipk;
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("IPK: " + ipk);
        System.out.println("Status: " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());
    }

    public String cekKelulusan() {
        return ipk >= IPK_LULUS ? "Lulus" : "Belum Lulus";
    }

    public String hitungPredikat() {
        if (ipk >= 3.75) return "Dengan Pujian";
        if (ipk >= 3.50) return "Sangat Memuaskan";
        if (ipk >= IPK_LULUS) return "Memuaskan";
        return "Perlu Perbaikan";
    }
}
