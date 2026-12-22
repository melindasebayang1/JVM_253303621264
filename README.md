# Character Manager — TP12 (Java Visual SIH-6406)

## Sprint #5 — Layout, UI Responsif & Analisis MVC

**Nama:** Melinda Sabella Br Sebayang  
**NIM:** 253303621264  
**Mata Kuliah:** Java Visual  
**Branch:** `sprint-5`

---

## A. Deskripsi Project

Character Manager merupakan aplikasi desktop berbasis Java Swing untuk menampilkan dan mengelola data karakter. Pada Sprint #5, aplikasi dikembangkan dengan menerapkan Layout Manager agar tampilan lebih terstruktur dan responsif ketika ukuran jendela berubah.

## B. Implementasi Layout

Aplikasi menggunakan `BorderLayout` sebagai layout utama dengan empat bagian:

- **NORTH:** Header aplikasi dan informasi statistik.
- **CENTER:** Daftar kartu karakter di dalam `JScrollPane`.
- **EAST:** Legenda role karakter.
- **SOUTH:** Status aplikasi dan informasi versi v0.5.

Daftar karakter menggunakan `GridLayout` agar kartu tersusun dalam dua kolom. Legenda role menggunakan `BoxLayout.Y_AXIS` agar setiap role tersusun secara vertikal.

## Struktur Folder Project

CharacterManager/
│
├── src/
│   ├── Main.java
│   │
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterType.java
│               │   └── CharacterManager.java
│               │
│               └── view/
│                   ├── AppTheme.java
│                   └── MainWindow.java
│
├── screenshots/
│   ├── tp8-sebelum.png
│   ├── tp8-sesudah.png
│   ├── tp10-sebelum.png
│   ├── tp10-sesudah.png
│   ├── tp12-awal.png
│   ├── tp12-lebar.png
│   └── tp12-kecil.png
│
├── README.md
└── .gitignore

### Penjelasan Struktur Folder

| Folder/File | Fungsi |
|---|---|
| `src/` | Menyimpan source code Java. |
| `Main.java` | Menjalankan aplikasi. |
| `model/` | Mengelola data karakter dan jenis role. |
| `view/` | Mengatur tampilan aplikasi dan tema. |
| `screenshots/` | Menyimpan bukti tampilan setiap sprint. |
| `README.md` | Dokumentasi project. |
| `.gitignore` | Mengabaikan file yang tidak perlu diunggah ke GitHub. |



## C. Wireframe Tampilan

```text
+------------------------------------------------------+
| NORTH: CHARACTER MANAGER - SPRINT #5                 |
| Total Karakter             Rata-rata Level           |
+--------------------------------------+---------------+
| CENTER                               | EAST          |
|                                      |               |
| [Character Card] [Character Card]    | LEGENDA ROLE  |
| [Character Card] [Character Card]    | WARRIOR       |
| [Character Card] [Character Card]    | MAGE          |
| [Character Card] [Character Card]    | ARCHER        |
|                                      | HEALER        |
|       Daftar karakter dapat di-scroll                |
+--------------------------------------+---------------+
| SOUTH: Status aplikasi                       v0.5    |
+------------------------------------------------------+
```

## D. Screenshot Pengujian

Simpan screenshot di folder `screenshots/` dengan nama berikut:

1. `tp12-awal.png` — tampilan ukuran awal. ![alt text](tp12-awal.png) <img width="1366" height="768" alt="tp12-awal" src="https://github.com/user-attachments/assets/feb5b8e1-9315-45e3-80b4-bc672252f3d3" />

2. `tp12-lebar.png` — tampilan ketika jendela diperlebar. ![alt text](tp12-lebar.png) <img width="1366" height="768" alt="tp12-lebar" src="https://github.com/user-attachments/assets/cdb3e49d-90a2-43ae-a537-73e52446ae60" />

3. `tp12-kecil.png` — tampilan ketika jendela diperkecil dan scrollbar terlihat.  
![alt text](tp12-kecil.png)
<img width="733" height="512" alt="tp12-kecil" src="https://github.com/user-attachments/assets/eae18dd5-7b18-4beb-b622-e80c444417b7" />


### Hasil Pengujian Responsif

| Pengujian | Prediksi | Hasil |
|---|---|---|
| Ukuran awal | Kartu dan legenda terlihat | Berhasil |
| Jendela diperlebar | Area tampilan menyesuaikan | Sesuai pengamatan |
| Jendela diperkecil | Scrollbar membantu melihat daftar | Sesuai pengamatan |

## E. Struktur Panel

Panel utama menggunakan `BorderLayout`. Di dalamnya terdapat panel header, panel daftar karakter, panel legenda, dan panel status. Daftar karakter dibungkus menggunakan `JScrollPane`, sedangkan kartu karakter ditempatkan pada panel tersendiri. Struktur panel bertingkat ini membuat setiap bagian tampilan dapat diatur secara terpisah.

Panel statistik menggunakan `GridLayout` agar informasi jumlah karakter dan rata-rata level tersusun rapi. `FlowLayout` tidak dipilih karena susunan statistik lebih mudah dibaca jika menggunakan pembagian area yang konsisten.

## F. Analisis MVC

Pada aplikasi ini, Character.java berfungsi sebagai Model
yang menyimpan informasi karakter seperti nama, level,
dan jenis karakter. CharacterManager.java bertugas
mengelola kumpulan data karakter. Sementara itu,
MainWindow.java berfungsi sebagai View yang menampilkan
data karakter dalam bentuk kartu menggunakan komponen
Java Swing.

Pemisahan ini memudahkan pengembangan aplikasi karena
perubahan tampilan tidak harus mengubah struktur data
dan logika pengelolaan karakter.

## G. Google Docs

Dokumen analisis Sprint #5:
https://docs.google.com/document/d/162KEu9WCX854sIXDDcUYFpqJlYcUPYGz/edit?usp=drive_link&ouid=114747620289340159408&rtpof=true&sd=true

## H. Cara Menjalankan Program

Jalankan perintah berikut dari folder utama project:

```bash
rm -rf out
javac -d out src/Main.java src/com/unpri/charactermanager/model/*.java src/com/unpri/charactermanager/view/*.java
java -cp out Main
```

