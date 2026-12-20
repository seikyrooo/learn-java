public record Book(String code, String title, String author) {

    @Override
    public String toString() {
        return "Kode: " + code + " | Judul: " + title + " | Penulis: " + author;
    }
}
