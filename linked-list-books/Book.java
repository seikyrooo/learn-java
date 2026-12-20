/**
 * Class Book menyimpan data satu buku, yaitu kode, judul, dan penulis.
 */
public class Book {
    private final String code;
    private final String title;
    private final String author;

    /**
     * Constructor untuk membuat objek buku baru.
     */
    public Book(String code, String title, String author) {
        this.code = code;
        this.title = title;
        this.author = author;
    }

    /**
     * Mengembalikan kode buku.
     */
    public String getCode() {
        return code;
    }

    /**
     * Mengembalikan judul buku.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Mengembalikan nama penulis buku.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Mengubah data buku menjadi teks agar mudah ditampilkan.
     */
    @Override
    public String toString() {
        return "Kode: " + code + " | Judul: " + title + " | Penulis: " + author;
    }
}
