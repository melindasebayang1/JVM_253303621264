
# Character Manager — TP8 (Java Visual SIH-6406)

## Informasi Tugas
- Nama: Melinda Sabella Br Sebayang
- NIM: 253303621264
- Mata Kuliah: Java Visual
- Sprint: Sprint #3 — MainWindow, Data Dinamis & Analisis MVC

## Deskripsi Proyek
Character Manager adalah aplikasi Java berbasis Swing untuk mengelola dan menampilkan data karakter. Pada Sprint #3 (TP8), aplikasi dikembangkan dengan menambahkan jendela utama (`MainWindow`), menampilkan daftar karakter secara dinamis, serta menghitung jumlah dan rata-rata level karakter.

## Fitur
1. Menambahkan data karakter melalui `CharacterManager`.
2. Menampilkan nama, tipe, dan level setiap karakter.
3. Menampilkan total karakter.
4. Menghitung dan menampilkan rata-rata level karakter.
5. Menampilkan antarmuka menggunakan Java Swing.
6. Menjalankan aplikasi melalui `SwingUtilities.invokeLater()`.

## Struktur Folder
```text
CharacterManager/
├── src/
│   ├── Main.java
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterType.java
│               │   └── CharacterManager.java
│               └── view/
│                   └── MainWindow.java
├── screenshots/
│   ├── tp8-sebelum.png
│   └── tp8-sesudah.png
└── README.md
```

## Karakter yang Ditampilkan
Aplikasi menampilkan enam karakter berikut:
- Arjuna — WARRIOR, level 2.
- Merlin — MAGE, level 5.
- Luna — ARCHER, level 3.
- Aurora — HEALER, level 4.
- Ragnar — WARRIOR, level 8.
- Selena — MAGE, level 6.

Ragnar ditambahkan sebagai karakter Warrior dengan level tinggi. Selena ditambahkan sebagai karakter Mage untuk menambah variasi karakter dan menunjukkan bahwa daftar dapat menampilkan data dari tipe yang berbeda.

## Hasil Pengujian
Sebelum karakter Selena ditambahkan, aplikasi menampilkan lima karakter dengan rata-rata level 4,40.

![Screenshot sebelum perubahan] ![alt text](tp8-sebelum.png)

Setelah Selena ditambahkan, aplikasi menampilkan enam karakter dengan rata-rata level 4,67.

![Screenshot sesudah perubahan] ![alt text](tp8-sesudah.png)


## Alur Program dan Konsep MVC
Program dimulai dari `Main.java`, yang membuat objek `CharacterManager` dan memasukkan data karakter. Selanjutnya, objek tersebut diberikan kepada `MainWindow` untuk ditampilkan. `MainWindow` mengambil daftar karakter melalui `getAllCharacters()` dan menggunakan perulangan untuk membuat tampilan setiap karakter, kemudian menampilkan total karakter dan rata-rata level. Dalam pembagian sederhana ini, package `model` menyimpan serta mengelola data, sedangkan package `view` bertugas menampilkan data kepada pengguna.

## Cara Menjalankan Program
Pastikan Java JDK sudah terpasang. Buka terminal pada folder proyek, kemudian jalankan:

```bash
javac -d out src/Main.java src/com/unpri/charactermanager/model/*.java src/com/unpri/charactermanager/view/*.java
java -cp out Main
```

## Dokumentasi Analisis
Analisis teori dan pembahasan Sprint #3 (TP8) tersedia pada Google Docs:

**Link Google Docs:** 

## Hasil Pengujian

Sebelum karakter Selena ditambahkan, aplikasi menampilkan lima karakter dengan rata-rata level 4,40.

![Screenshot sebelum perubahan](screenshots/tp8-sebelum.png)

Setelah karakter Selena ditambahkan, aplikasi menampilkan enam karakter dengan rata-rata level 4,67.

![Screenshot sesudah perubahan] ![alt text](tp8-sesudah-1.png)

## Alur Program dan Konsep MVC

Program dimulai dari `Main.java`, yang membuat objek `CharacterManager` dan memasukkan data karakter. Selanjutnya, objek tersebut diberikan kepada `MainWindow` untuk ditampilkan. `MainWindow` mengambil daftar karakter melalui `getAllCharacters()` dan menggunakan perulangan untuk membuat tampilan setiap karakter, kemudian menampilkan total karakter dan rata-rata level. Dalam pembagian sederhana ini, package `model` menyimpan serta mengelola data, sedangkan package `view` bertugas menampilkan data kepada pengguna.

## Cara Menjalankan Program

Pastikan Java JDK sudah terpasang. Buka terminal pada folder proyek, kemudian jalankan:

```bash
javac -d out src/Main.java src/com/unpri/charactermanager/model/*.java src/com/unpri/charactermanager/view/*.java
java -cp out Main
```

## Dokumentasi Analisis

Analisis teori dan pembahasan Sprint #3 (TP8) tersedia pada Google Docs:

[Klik di sini untuk membuka Google Docs TP8] https://docs.google.com/document/d/1zr9B2JIlGhYWksL5zEZTx-Pj13r2BNqq/edit?usp=drive_link&ouid=114747620289340159408&rtpof=true&sd=true
