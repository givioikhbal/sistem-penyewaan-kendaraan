# Sistem Penyewaan Kendaraan

Aplikasi console Java sederhana untuk menyewa dan mengembalikan kendaraan (mobil dan motor). Dibuat untuk tugas mata kuliah Pemrograman Berorientasi Objek.

## Fitur
- Melihat daftar kendaraan dan statusnya
- Menyewa kendaraan (diskon 10% untuk sewa 3 hari atau lebih, asuransi Rp50.000 untuk mobil)
- Mengembalikan kendaraan berdasarkan plat nomor

## Struktur
```
rental/
  Kendaraan.java
  Mobil.java
  Motor.java
  Penyewa.java
  Main.java
```

## Cara menjalankan
Pastikan JDK 17 atau lebih baru sudah terpasang, lalu jalankan di folder proyek:
```
javac -d out rental/*.java
java -cp out rental.Main
```
