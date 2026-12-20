# Belajar Java

Lima latihan Java tanpa library tambahan. Satu folder satu program.

| Program | Isi |
|---|---|
| `academic-services` | Data mahasiswa, status lulus, dan predikat dari IPK |
| `music-area` | Playlist dengan dua peran: admin menambah lagu, member mencari lagu |
| `linked-list-books` | Data buku di linked list buatan sendiri |
| `stack-queue-cashier` | Antrian kasir dengan queue, riwayat transaksi dengan stack |
| `array-vs-arraylist` | Waktu operasi dasar di `int[]` dan `ArrayList<Integer>` |

## Menjalankan

Lewat Docker, sebutkan nama programnya:

```sh
docker build -t learn-java .
docker run --rm -it learn-java music-area
```

Dengan JDK 21:

```sh
javac -d out/music-area music-area/*.java
java -cp out/music-area Main
```

## Array dan ArrayList

Contoh hasil `array-vs-arraylist`. Angkanya berbeda di tiap mesin.

```
Rata-rata per operasi pada 10000 elemen, dalam nanodetik

Operasi            Array ArrayList
Traversal            849      4669
Linear search        946      3395
Binary search         59        84
Insert              5444       402
Delete              4275       301
```

Array lebih cepat dibaca karena nilainya tersimpan berurutan, sedangkan `ArrayList` menyimpan referensi ke objek `Integer`. Untuk insert dan delete di tengah kebalikannya: array harus dibuat ulang dan disalin semua, `ArrayList` cukup menggeser elemen setelah posisi itu.
