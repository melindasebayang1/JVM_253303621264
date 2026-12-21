# Character Manager — Sprint #6 (TP14)

## Form Input, Validasi & Analisis MVC

Sprint 6 mengembangkan aplikasi Character Manager dengan menambahkan fitur form input karakter dan validasi data.

### 1. Fitur yang Dikembangkan

- Form input nama karakter menggunakan JTextField.
- Pemilihan role menggunakan JComboBox.
- Pemilihan level menggunakan JSpinner.
- Validasi nama kosong.
- Validasi panjang nama maksimal 30 karakter.
- Validasi format nama.
- Validasi nama duplikat.
- Validasi level karakter antara 1–99.
- Role MAGE memiliki batas level maksimal 60.
- Karakter baru langsung ditampilkan pada daftar kartu.
- Statistik dan jumlah role diperbarui secara otomatis.

### 2. Screenshot Pengujian

#### A. Validasi Nama Kosong

![Validasi Nama Kosong] : ![alt text](tp14-kosong.png)
<img width="1366" height="768" alt="tp14-kosong" src="https://github.com/user-attachments/assets/cd0d223c-e137-4d53-accd-6416b86ab8f8" />


#### B. Validasi Nama Duplikat

![Validasi Nama Duplikat] : ![alt text](tp14-duplikat.png)
<img width="1366" height="768" alt="tp14-duplikat" src="https://github.com/user-attachments/assets/a9ba8451-fb13-4b39-8707-3f33a2dacb0d" />


#### C. Berhasil Menambahkan Karakter

![Karakter Berhasil Ditambahkan] : ![alt text](tp14-duplikat-1.png)
<img width="1366" height="768" alt="tp14-berhasil" src="https://github.com/user-attachments/assets/60897a57-e6ac-4097-bab0-b0f9159c2f8a" />


### 3. Hasil Pengujian

| No. | Pengujian | Hasil yang Diharapkan | Hasil Aktual |
|---|---|---|---|
| 1 | Nama kosong | Ditolak | Berhasil |
| 2 | Nama duplikat | Ditolak | Berhasil |
| 3 | Nama lebih dari 30 karakter | Ditolak | Berhasil |
| 4 | Nama dengan dua spasi berurutan | Ditolak | Berhasil |
| 5 | MAGE level 61 | Ditolak | Berhasil |
| 6 | WARRIOR level 10 | Diterima | Berhasil |
| 7 | Nama dengan spasi awal/akhir | Spasi dibersihkan | Berhasil |
| 8 | Level di luar batas | Ditolak | Berhasil |

### 4. Analisis MVC

Pada Sprint 6, View bertanggung jawab menerima input dan memberikan pesan validasi kepada pengguna. Model bertanggung jawab menjaga aturan data karakter, seperti nama yang tidak boleh kosong, batas level, dan aturan role MAGE.

CharacterFormPanel berkomunikasi dengan CharacterManager untuk menambahkan karakter. Setelah data berhasil ditambahkan, MainWindow menjalankan refreshList() agar kartu karakter, statistik, dan legenda role diperbarui.

### 5. Kesimpulan

Sprint 6 berhasil menambahkan form input karakter dan validasi pada aplikasi Character Manager. Validasi dilakukan pada View dan Model agar data yang masuk tetap sesuai aturan. Pengembangan ini menjadi dasar untuk pemisahan tanggung jawab MVC yang lebih baik pada sprint berikutnya.

## 6. Dokumentasi Google Docs
    https://docs.google.com/document/d/1-xe8z5BgpyGrWSVrDoedPaj2UlVf7ROK/edit?usp=drive_link&ouid=114747620289340159408&rtpof=true&sd=true
