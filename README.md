# Character Manager — TP10 (Java Visual SIH-6406)

## Identitas Mahasiswa

- **Nama:** Melinda Sabella Br Sebayang
- **NIM:** 253303621264
- **Mata Kuliah:** Java Visual
- **Tugas:** TP10 — Character Manager Sprint #4


## Deskripsi Proyek

Character Manager merupakan aplikasi desktop berbasis Java Swing untuk menampilkan dan mengelola data karakter. Pada Sprint #4, aplikasi dikembangkan dengan menambahkan sistem tema menggunakan class `AppTheme`, pengaturan properti komponen Swing, serta penerapan konsep MVC.

## Fitur Aplikasi

1. Menggunakan `AppTheme.java` untuk mengatur warna, font, dan border.
2. Menampilkan warna kartu berbeda berdasarkan role karakter.
3. Menampilkan level minimal 5 dengan tulisan emas dan tebal.
4. Menggunakan konstanta `HIGH_LEVEL_THRESHOLD`.
5. Menampilkan tooltip berisi informasi HP dan ATK.
6. Menggunakan border berbeda berdasarkan role karakter.
7. Menggunakan `setOpaque(true)` agar warna latar kartu terlihat.
8. Menggunakan `pack()` untuk menyesuaikan ukuran jendela.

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
│                   ├── AppTheme.java
│                   └── MainWindow.java
├── screenshots/
│   ├── tp10-sebelum.png
│   └── tp10-sesudah.png
└── README.md
```

## Hasil Pengujian

### 1. Sebelum Perubahan — MainWindow v0.3

Tampilan aplikasi sebelum menggunakan AppTheme.
![alt text](tp10-sebelum.png)
<img width="835" height="593" alt="tp10-sebelum" src="https://github.com/user-attachments/assets/b9d1e47e-1817-455b-8890-a16b63c05cc9" />



### 2. Sesudah Perubahan — MainWindow v0.4

Tampilan aplikasi setelah menggunakan AppTheme, warna kartu berdasarkan role, dan highlight level tinggi.
![alt text](tp10-sesudah.png)
<img width="816" height="580" alt="tp10-sesudah" src="https://github.com/user-attachments/assets/2ec1ad99-2508-4f6c-be66-06805f197f98" />


## Penjelasan AppTheme

Warna disimpan di dalam class `AppTheme` agar pengaturan tampilan aplikasi terpusat dan mudah diubah. Warna merupakan bagian dari View, bukan bagian dari data karakter yang dikelola oleh Model. Jika warna disimpan di dalam class `Character`, Model akan bergantung pada kebutuhan tampilan dan sulit digunakan kembali pada tampilan lain. Dengan menggunakan `AppTheme`, kode `MainWindow` menjadi lebih rapi, konsisten, dan mudah dikembangkan.

## Dua Properti Tambahan

**1. Tooltip HP dan ATK**

Tooltip menampilkan informasi hit point dan attack ketika pengguna mengarahkan kursor ke kartu karakter. Fitur ini membantu pengguna melihat informasi tambahan tanpa membuat tampilan kartu terlalu penuh.

**2. Border berbeda berdasarkan role**

Setiap role karakter memiliki warna border berbeda. Hal ini membantu pengguna mengenali jenis karakter secara visual.

## Mini-Challenge

Batas level tinggi disimpan dalam konstanta:

`HIGH_LEVEL_THRESHOLD = 5`

Karakter dengan level minimal 5 ditampilkan menggunakan tulisan berwarna emas dan tebal. Penggunaan konstanta memudahkan perubahan batas level tanpa harus mengubah banyak bagian kode.

## Data Karakter

| No. | Nama | Role | Level |
|---|---|---|---:|
| 1 | Arjuna | WARRIOR | 2 |
| 2 | Merlin | MAGE | 5 |
| 3 | Luna | ARCHER | 3 |
| 4 | Aurora | HEALER | 4 |
| 5 | Ragnar | WARRIOR | 8 |
| 6 | Selena | MAGE | 6 |

Jumlah karakter: **6 karakter**

Rata-rata level: **4,67**

## Penerapan Konsep MVC


Aplikasi menerapkan konsep Model-View-Controller. Model terdiri dari class `Character`, `CharacterType`, dan `CharacterManager` yang bertugas menyimpan serta mengelola data karakter. View terdiri dari `MainWindow` dan `AppTheme` yang bertugas mengatur tampilan aplikasi. Class `Main` membuat objek karakter, memasukkan data ke dalam manager, dan menjalankan aplikasi menggunakan `SwingUtilities.invokeLater()`.

## Cara Menjalankan Program

Kompilasi program:

```bash
javac -d out src/Main.java src/com/unpri/charactermanager/model/*.java src/com/unpri/charactermanager/view/*.java
```

Jalankan program:

```bash
java -cp out Main
```

## Kesimpulan

Pada Sprint #4, aplikasi Character Manager dikembangkan dengan menambahkan sistem tema, pengaturan properti komponen Swing, dan penerapan konsep MVC. Aplikasi dapat menampilkan warna kartu berdasarkan role, memberikan highlight pada karakter dengan level tinggi, serta menampilkan informasi tambahan melalui tooltip. Pengaturan tampilan dipisahkan ke dalam class `AppTheme` agar kode lebih terstruktur dan mudah dipelihara.

## Link Google Docs

[Dokumen Analisis TP10 — Sprint #4]
https://docs.google.com/document/d/1yIpkHNGPXMFWxlMElicoQ0A9md5oSv7X/edit?usp=sharing&ouid=114747620289340159408&rtpof=true&sd=true
