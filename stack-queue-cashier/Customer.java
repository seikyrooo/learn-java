/**
 * Class Customer menyimpan data pelanggan yang masuk ke antrian kasir.
 */
public class Customer {
    private final String queueNumber;
    private final String name;
    private final double totalBelanja;

    /**
     * Constructor untuk membuat objek pelanggan baru.
     */
    public Customer(String queueNumber, String name, double totalBelanja) {
        this.queueNumber = queueNumber;
        this.name = name;
        this.totalBelanja = totalBelanja;
    }

    /**
     * Mengembalikan nomor antrian pelanggan.
     */
    public String getQueueNumber() {
        return queueNumber;
    }

    /**
     * Mengembalikan nama pelanggan.
     */
    public String getName() {
        return name;
    }

    /**
     * Mengembalikan total belanja pelanggan.
     */
    public double getTotalBelanja() {
        return totalBelanja;
    }

    /**
     * Mengubah data pelanggan menjadi teks agar mudah ditampilkan.
     */
    @Override
    public String toString() {
        return "Nomor: " + queueNumber + " | Nama: " + name + " | Total Belanja: " + formatAmount(totalBelanja);
    }

    /**
     * Mengatur format angka total belanja saat ditampilkan.
     */
    private String formatAmount(double amount) {
        if (amount == Math.floor(amount)) {
            return String.format("%.0f", amount);
        }
        return String.format("%.2f", amount);
    }
}
