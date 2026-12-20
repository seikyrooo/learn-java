import java.util.Locale;

public record Customer(String queueNumber, String name, long total) {

    @Override
    public String toString() {
        String rupiah = String.format(Locale.forLanguageTag("id-ID"), "Rp%,d", total);
        return "Nomor: " + queueNumber + " | Nama: " + name + " | Total Belanja: " + rupiah;
    }
}
