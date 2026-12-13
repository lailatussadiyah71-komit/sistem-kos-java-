# Latihan GUI Java Swing: Sistem Kos (Pemilik)

Aplikasi sederhana bagi pemilik kos untuk mencatat penghuni kamar, tanggal masuk, jatuh tempo, harga sewa, dan status pembayaran. Data hanya disimpan selama aplikasi berjalan. Data awal hanyalah contoh.

## Cara Menjalankan
Membutuhkan JDK 8 atau lebih baru.

```
javac SistemKos.java
java SistemKos
```

## 5 Komponen Utama GUI

| No | Komponen | Class / Interface | Kegunaan |
|----|----------|-------------------|----------|
| 1 | Top-level Container | `JFrame` | Jendela utama aplikasi |
| 2 | Intermediate Container | `JPanel`, `JScrollPane` | `JPanel` mengelompokkan judul, form, dan tombol; `JScrollPane` membungkus tabel |
| 3 | Atomic Component | `JLabel`, `JTextField`, `JComboBox`, `JButton`, `JTable` | Label, input data, pilihan kamar, tombol, dan tabel penghuni |
| 4 | Layout Classes | `BorderLayout`, `GridLayout`, `FlowLayout` | Susunan utama, form 5 baris x 2 kolom, dan deretan tombol |
| 5 | Event Listener | `ActionListener`, `KeyAdapter`, `WindowAdapter` | Menangani aksi pengguna (lihat di bawah) |

## Event Method yang Di-override

| Interface / Adapter | Method | Fungsi |
|---------------------|--------|--------|
| `ActionListener` (interface) | `actionPerformed` | Tombol Tambah Penghuni, Tandai Lunas, dan Hapus |
| `KeyAdapter` (adapter) | `keyTyped` | Kolom harga hanya menerima angka |
| `WindowAdapter` (adapter) | `windowClosing` | Konfirmasi sebelum keluar |

## Screenshot

### Tampilan awal
![Tampilan awal](screenshot/1.%20%20tampilan%20awal.png)

### Penghuni ditambahkan dan ditandai lunas
![Tambah dan lunas](screenshot/2.tampilan%20tambah%20dan%20lunas.png)

### Peringatan jika belum memilih penghuni
![Peringatan](screenshot/3.%20tampilan%20peringatan.png)
