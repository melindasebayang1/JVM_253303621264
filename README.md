
# Character Manager — TP5 (Java Visual SIH-6406)

## Identitas Mahasiswa

- Nama: Melinda Sabella Br Sebayang
- NIM: 253303621264
- Mata Kuliah: Java Visual SIH-6406

## Deskripsi Project

Character Manager Sprint 2 merupakan aplikasi berbasis Java yang digunakan untuk mengelola data karakter menggunakan ArrayList.

Pada sprint ini, aplikasi dikembangkan dengan menerapkan konsep Object-Oriented Programming (OOP), encapsulation, object reference, equals(), dan analisis data karakter.

## A. Fitur Utama CharacterManager

1. **addCharacter()**  
   Menambahkan karakter baru ke dalam daftar dan menolak karakter dengan nama duplikat.

2. **findByName()**  
   Mencari karakter berdasarkan nama.

3. **removeCharacter()**  
   Menghapus karakter berdasarkan nama.

4. **getTotalCharacters()**  
   Menghitung jumlah seluruh karakter.

5. **getAllCharacters()**  
   Mengembalikan salinan ArrayList agar daftar asli tidak dapat diubah secara langsung.

6. **equals()**  
   Membandingkan dua karakter berdasarkan nama tanpa membedakan huruf besar dan kecil.

## B. Mini Challenge dan Analytics

1. **getAverageLevel()**  
   Menghitung rata-rata level karakter. Jika daftar kosong, hasilnya adalah 0.

2. **findByType()**  
   Mencari semua karakter berdasarkan jenisnya, seperti WARRIOR, MAGE, ARCHER, dan HEALER.

## C. Fitur Tambahan: findStrongest()

Fitur tambahan yang dibuat adalah `findStrongest()`, yaitu method untuk mencari karakter dengan level tertinggi dalam daftar.

Fitur ini berguna untuk mengetahui karakter yang memiliki level paling tinggi. Jika daftar karakter kosong, method akan mengembalikan null.

## D. Encapsulation dan Object Reference

ArrayList pada CharacterManager menggunakan akses private agar data karakter tidak dapat diakses langsung dari luar class.

Method `getAllCharacters()` mengembalikan salinan ArrayList menggunakan `new ArrayList<>(characters)`. Dengan cara ini, perubahan pada daftar salinan tidak memengaruhi jumlah data pada daftar asli.

## Struktur Folder Project

```text
CharacterManager/
├── src/
│   ├── Main.java
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               └── model/
│                   ├── Character.java
│                   ├── CharacterType.java
│                   └── CharacterManager.java
├── screenshots/
│   └── output-tp5.png
├── README.md
└── .gitignore
```

## Screenshot Hasil Program

Screenshot hasil pengujian Character Manager Sprint 2:

![alt text](output-tp5.png)

Pengujian program meliputi:

- Menambahkan karakter.
- Menolak nama karakter duplikat.
- Mencari karakter berdasarkan nama.
- Menghapus karakter.
- Menghitung total karakter.
- Menghitung rata-rata level.
- Mencari karakter berdasarkan tipe.
- Mencari karakter dengan level tertinggi.
- Menguji salinan ArrayList.
- Menguji perbandingan objek menggunakan equals().
- Menguji rata-rata level ketika daftar kosong.

## Cara Menjalankan Program

### 1. Kompilasi

```bash
javac -d out src/Main.java src/com/unpri/charactermanager/model/*.java
```

### 2. Menjalankan Program

```bash
java -cp out Main
```

## Google Docs — Analisis Sprint 2

Link Google Docs:

[https://docs.google.com/document/d/1hF3QBQw35HsX_ydSTJa3J_FwRMvkPRTS/edit?usp=drive_link&ouid=114747620289340159408&rtpof=true&sd=true]


