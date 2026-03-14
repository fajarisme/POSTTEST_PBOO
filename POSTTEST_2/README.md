# Posttest 2

## Sistem Pemesanan Tiket Pesawat

Program ini merupakan pengembangan dari project sebelumnya dengan menerapkan konsep **Object Oriented Programming (OOP)** pada Java, khususnya **Encapsulation**, **Access Modifier**, serta penggunaan **Setter dan Getter**.

### Deskripsi Program

Program ini dibuat untuk mengelola data pemesanan tiket pesawat secara sederhana melalui terminal.
Pengguna dapat menambahkan data tiket, melihat daftar tiket yang tersedia, serta menghapus data tiket.

### Fitur Program

1. Menambahkan data tiket pesawat
2. Menampilkan daftar tiket pesawat
3. Menghapus data tiket pesawat

### Struktur Program

Program terdiri dari beberapa class utama:

* **TiketPesawat.java**
  Class ini digunakan untuk menyimpan atribut data tiket seperti kode tiket, maskapai, asal, tujuan, dan harga.
  Pada class ini diterapkan konsep encapsulation dengan menggunakan access modifier `private` serta method `getter` dan `setter`.

* **SistemTiket.java**
  Class ini berfungsi untuk mengelola data tiket pesawat seperti menambahkan data, menampilkan data, dan menghapus data tiket.

* **Main.java**
  Class utama yang berisi method `main` untuk menjalankan program dan menampilkan menu kepada pengguna.

### Konsep OOP yang Digunakan

1. **Encapsulation**
   Data pada class `TiketPesawat` dibuat private agar tidak dapat diakses langsung dari luar class.

2. **Access Modifier**
   Program menggunakan beberapa access modifier seperti `private` dan `public` untuk mengatur akses terhadap atribut dan method.

3. **Getter dan Setter**
   Digunakan untuk mengambil dan mengubah nilai atribut pada class `TiketPesawat`.

### Cara Menjalankan Program

1. Compile semua file Java:

```
javac *.java
```

2. Jalankan program:

```
java Main
```
