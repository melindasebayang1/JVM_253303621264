# Character Manager — TP8 (Java Visual SIH-6406)

## Identitas Mahasiswa

- **Nama:** Melinda Sabella Br Sebayang
- **NIM:** 253303621264
- **Mata Kuliah:** Java Visual
- **Tugas:** TP8 — Character Manager Sprint #3

## Deskripsi Proyek

Character Manager merupakan aplikasi desktop berbasis Java Swing yang digunakan untuk menampilkan dan mengelola data karakter. Pada Sprint #3, aplikasi dikembangkan dengan membuat tampilan utama menggunakan class `MainWindow`, menampilkan data karakter secara dinamis, serta menghitung jumlah dan rata-rata level karakter.

Aplikasi ini menerapkan konsep Object-Oriented Programming (OOP) dan Model-View-Controller (MVC) agar kode program lebih terstruktur dan mudah dikembangkan.

## Fitur Aplikasi

1. Menampilkan daftar karakter dalam aplikasi.
2. Menampilkan nama, tipe, dan level setiap karakter.
3. Menampilkan jumlah seluruh karakter.
4. Menghitung rata-rata level karakter secara otomatis.
5. Menampilkan data karakter menggunakan perulangan.
6. Menggunakan `JFrame` sebagai jendela utama aplikasi.
7. Menjalankan aplikasi menggunakan `SwingUtilities.invokeLater()`.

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

## Hasil Pengujian

Pengujian dilakukan dengan menjalankan aplikasi dan melihat perubahan jumlah karakter serta rata-rata level.

### 1. Sebelum Perubahan

Sebelum karakter Selena ditambahkan, aplikasi menampilkan lima karakter dengan rata-rata level 4,40.

![Screenshot sebelum perubahan]
![alt text](tp8-sebelum.png)
<img width="829" height="582" alt="tp8-sebelum (2)" src="https://github.com/user-attachments/assets/f7f1973f-f87a-4174-b236-06c4703b1c81" />




### 2. Sesudah Perubahan

Setelah karakter Selena ditambahkan, aplikasi menampilkan enam karakter dengan rata-rata level 4,67.

![Screenshot sesudah perubahan]
![alt text](tp8-sesudah.png)
<img width="837" height="591" alt="tp8-sesudah" src="https://github.com/user-attachments/assets/903ed8f6-fedc-437d-86f9-e54b7b5ef75a" />


## Data Karakter

Karakter yang digunakan dalam pengujian aplikasi:

| No. | Nama | Tipe | Level |
|---|---|---|---:|
| 1 | Arjuna | WARRIOR | 2 |
| 2 | Merlin | MAGE | 5 |
| 3 | Luna | ARCHER | 3 |
| 4 | Aurora | HEALER | 4 |
| 5 | Ragnar | WARRIOR | 8 |
| 6 | Selena | MAGE | 6 |

Jumlah karakter: **6 karakter**

Rata-rata level: **4,67**

## Cara Menjalankan Program

Pastikan Java JDK sudah terpasang dan terminal berada di folder utama `CharacterManager`.

Jalankan perintah berikut:

```bash
javac -d out src/Main.java src/com/unpri/charactermanager/model/*.java src/com/unpri/charactermanager/view/*.java
```

Setelah proses kompilasi berhasil, jalankan aplikasi dengan perintah:

```bash
java -cp out Main
```

## Penerapan Konsep MVC

Aplikasi Character Manager menerapkan konsep Model-View-Controller (MVC).

1. **Model:** Berisi class `Character`, `CharacterType`, dan `CharacterManager` yang bertugas menyimpan serta mengelola data karakter.
2. **View:** Berisi class `MainWindow` yang bertugas menampilkan daftar karakter, jumlah karakter, dan rata-rata level pada jendela aplikasi.
3. **Main:** Membuat objek karakter, memasukkan data ke dalam `CharacterManager`, dan menjalankan tampilan menggunakan `SwingUtilities.invokeLater()`.

Dengan penerapan MVC, bagian pengelolaan data dan tampilan aplikasi menjadi lebih teratur serta mudah dikembangkan.

## Kesimpulan

Pada Sprint #3, aplikasi Character Manager berhasil dikembangkan dengan menambahkan tampilan utama menggunakan Java Swing. Data karakter ditampilkan secara dinamis menggunakan perulangan, serta aplikasi dapat menghitung jumlah dan rata-rata level karakter. Pengembangan ini juga membantu memahami penggunaan JFrame, SwingUtilities, OOP, dan konsep MVC dalam pembuatan aplikasi desktop Java.

## Link Google Docs

[Dokumen Analisis TP8 — Character Manager Sprint #3](https://docs.google.com/document/d/1zr9B2JIlGhYWksL5zEZTx-Pj13r2BNqq/edit?usp=drive_link)
