public record Lagu(String judul, String artis, int detik) {

    public void tampilkanInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Artis: " + artis);
        System.out.println("Durasi: " + formatDurasi(detik));
    }

    // 301 detik menjadi "5:01"
    public static String formatDurasi(int detik) {
        return String.format("%d:%02d", detik / 60, detik % 60);
    }
}
