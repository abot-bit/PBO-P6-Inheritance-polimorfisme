# ⚔️ Tugas Praktikum PBO - Pertemuan 6

Repositori ini berisi implementasi program simulasi pertempuran sederhana dalam Java yang mendemonstrasikan konsep-konsep dasar **Pemrograman Berorientasi Objek (Object-Oriented Programming - OOP)**. Program ini mensimulasikan seorang karakter pahlawan (Hero) yang melakukan berbagai jenis serangan (Fisik dan Sihir) terhadap musuh (Demon King).

---

## 🚀 Konsep OOP yang Diimplementasikan

Projek ini dibuat untuk menunjukkan pemahaman mendalam tentang pilar-pilar utama PBO:

### 1. Pewarisan (Inheritance)

- **Deskripsi:** Mekanisme di mana satu kelas mewarisi atribut dan metode dari kelas lain.
- **Penerapan:** Kelas `SeranganFisik` dan `SeranganSihir` merupakan subclass dari superclass `Serangan` (`extends Serangan`). Kedua subclass tersebut mewarisi variabel `nama` dan `jenisEfek` serta metode `getNama()` dan `getJenisEfek()`.

**Visualisasi Hierarki Pewarisan (Inheritance Tree):**

```text
Serangan (Superclass)
├── SeranganFisik (Subclass)
└── SeranganSihir (Subclass)
```

### 2. Polimorfisme (Polymorphism)

- **Deskripsi:** Kemampuan suatu objek untuk memiliki banyak bentuk, khususnya saat referensi superclass digunakan untuk merujuk ke objek subclass.
- **Penerapan:**
  - Di dalam `Main.java`, objek dideklarasikan menggunakan kelas induk `Serangan`, namun diinstansiasi dengan kelas anak:
    ```java
    Serangan pedang = new SeranganFisik();
    Serangan magic = new SeranganSihir();
    ```
  - Metode `serang(Serangan s)` pada `MainCharacter` menerima argumen bertipe superclass `Serangan`, sehingga dapat menerima objek berupa `SeranganFisik` maupun `SeranganSihir`.

### 3. Overloading Konstruktor (Constructor Overloading)

- **Deskripsi:** Mendefinisikan lebih dari satu konstruktor dalam kelas yang sama dengan daftar parameter yang berbeda.
- **Penerapan:** Kelas `SeranganFisik` dan `SeranganSihir` memiliki dua konstruktor:
  1. **Konstruktor Default (Tanpa Parameter):** Menginisialisasi senjata/sihir bawaan wajib (Pedang Suci & Sihir Cahaya).
  2. **Konstruktor Kustom (Dengan Parameter String):** Memungkinkan pembuatan senjata/sihir khusus bertema Naruto (misalnya _Kusanagi no Tsurugi_ dan _Amaterasu_).

### 4. Enkapsulasi (Encapsulation)

- **Deskripsi:** Pembatasan akses langsung ke data anggota suatu objek dan menyembunyikan detail implementasi menggunakan penentu akses (_access modifiers_).
- **Penerapan:**
  - Variabel `namaKarakter` dan `seranganAktif` di kelas `MainCharacter` dideklarasikan sebagai `private` dan hanya bisa diakses dalam kelas tersebut.
  - Variabel `nama` dan `jenisEfek` pada `Serangan` dideklarasikan sebagai `protected` agar bisa diakses langsung oleh subclassnya (`SeranganFisik` dan `SeranganSihir`), serta disediakan metode getter `getNama()` dan `getJenisEfek()` untuk akses dari luar.

---

## 📁 Struktur Proyek (Berdasarkan Pewarisan)

P6/
├── Main.java
├── MainCharacter.java
├── README.md
└── Serangan.java (Superclass)
├── SeranganFisik.java (Subclass)
└── SeranganSihir.java (Subclass)

````

### Detail Berkas Projek

Berikut adalah rincian file Java di dalam direktori praktikum ini:

| Nama File                                                                                          | Jenis Kelas  | Peran dalam Sistem |
|----------------------------------------------------------------------------------------------------|--------------|--------------------|
| 📄 [Serangan.java](file:///d:/PRAKTIKUM%20SEMESTER%202/praktikum%20PBO/P6/Serangan.java)          | **Superclass** | Kelas induk yang merepresentasikan konsep dasar serangan dengan atribut nama dan jenis efek. |
| 📄 [SeranganFisik.java](file:///d:/PRAKTIKUM%20SEMESTER%202/praktikum%20PBO/P6/SeranganFisik.java) | **Subclass** | Kelas turunan khusus untuk serangan fisik. Memiliki mekanisme overloading konstruktor. |
| 📄 [SeranganSihir.java](file:///d:/PRAKTIKUM%20SEMESTER%202/praktikum%20PBO/P6/SeranganSihir.java) | **Subclass** | Kelas turunan khusus untuk serangan sihir. Memiliki mekanisme overloading konstruktor. |
| 📄 [MainCharacter.java](file:///d:/PRAKTIKUM%20SEMESTER%202/praktikum%20PBO/P6/MainCharacter.java) | **Helper Class** | Mengelola informasi karakter (nama, status serangan aktif) dan mencetak aksi serta efek serangan. |
| 📄 [Main.java](file:///d:/PRAKTIKUM%20SEMESTER%202/praktikum%20PBO/P6/Main.java)                  | **Main Driver** | Titik masuk utama program (`main` method) yang menjalankan simulasi pertarungan. |

---

## 🛠️ Cara Menjalankan Program

Untuk menjalankan program ini secara lokal menggunakan Command Prompt / Terminal, ikuti langkah-langkah di bawah ini:

### 1. Kompilasi Semua Berkas Java
Pastikan JDK sudah terinstal dan berada pada PATH sistem Anda. Jalankan perintah kompilasi berikut di dalam direktori projek:
```bash
javac *.java
````

### 2. Jalankan Program Utama

Jalankan program utama `Main`:

```bash
java Main
```

---

## 📊 Hasil Output Program

Ketika program `Main` dieksekusi, output berikut akan dicetak pada konsol:

```text
Saya Uchiha Alby
Saya tergabung di kubu Hero, untuk menyerang Demon King

Saya memiliki senjata berupa Pedang Suci
Saya memiliki sihir berupa Sihir Cahaya
Saya memiliki senjata berupa Kusanagi no Tsurugi
Saya memiliki sihir berupa Ameterasu

Uchiha Alby menggunakan Pedang Suci
Uchiha Alby memberikan efek Physical Damage
Uchiha Alby menggunakan Sihir Cahaya
Uchiha Alby memberikan efek Magic Damage

Uchiha Alby menggunakan Kusanagi no Tsurugi
Uchiha Alby memberikan efek Physical Damage
Uchiha Alby menggunakan Ameterasu
Uchiha Alby memberikan efek Magic Damage
```

> [!NOTE]
> Program ini membagi keluaran menjadi dua bagian:
>
> 1. Inisialisasi Karakter Utama dan pendaftaran seluruh senjata/sihir yang dimiliki (baik bawaan wajib maupun kustom).
> 2. Demonstrasi serangan menggunakan senjata bawaan dan senjata bertema Naruto kustom (_Kusanagi no Tsurugi_ & _Amaterasu_) beserta efek kerusakannya masing-masing.

---
