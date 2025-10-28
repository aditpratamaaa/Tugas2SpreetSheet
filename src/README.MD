## Sistem Pemesanan Kamar Hotel

Program ini merupakan aplikasi **Java Console** sederhana untuk melakukan **pemesanan kamar hotel**.  
Pengguna dapat memilih tipe kamar, memasukkan jumlah malam menginap, dan sistem akan menampilkan **struk pembayaran** secara otomatis.

---

## 🚀 Fitur Utama
- Input nama tamu hotel
- Pilihan tipe kamar:
    - Standar — Rp300.000/malam
    - Deluxe — Rp500.000/malam
    - Suite — Rp800.000/malam
- Menghitung total biaya berdasarkan jumlah malam
- Menampilkan struk pemesanan lengkap

---


## 🧠 Penjelasan Program

### `MainApp.java`
- Mengelola input dari pengguna (nama tamu, tipe kamar, jumlah malam)
- Membuat objek `Hotel` dan memanggil method `pilihKamar()`
- Membuat objek `Pemesanan` untuk menghitung total biaya
- Menampilkan **struk pemesanan**

### `Hotel.java`
- Berisi daftar tipe kamar dan method `pilihKamar(int pilihan)`  
  untuk mengembalikan objek `Kamar` yang sesuai.

### `Kamar.java`
- Menyimpan informasi nama tipe kamar dan harga per malam.

### `Pemesanan.java`
- Menghitung total biaya (`harga × jumlah malam`)
- Menampilkan **nota/struk pemesanan**

---

## 📚 Cara Menjalankan Program
1. Buka proyek di IntelliJ IDEA
2. Jalankan file `MainApp.java`
3. Ikuti instruksi di terminal:

```bash
=== SISTEM PEMESANAN KAMAR HOTEL ===
Masukkan nama tamu: Adit
Pilih tipe kamar:

Standar - Rp300000/malam
Deluxe - Rp500000/malam
Suite - Rp800000/malam

Pilihan Anda: 2
Berapa malam menginap: 3
```
## Contoh output:
```bash
===== STRUK PEMESANAN =====
Nama Tamu : Adit
Tipe Kamar : Deluxe
Harga/Malam : Rp500000
Lama Menginap: 3 malam
Total Bayar : Rp1500000
```


## ✍️ Penulis
**Adit Pratama**  
Dibuat untuk latihan refactoring dan dokumentasi Java


