TP5DPBO

Saya M. Raffa Mizanul Insan dengan NIM 2409119 mengerjakan TP 6 dalam mata kuliah Desain Pemrograman Berorientasi Objek untuk keberkahan-Nya maka saya tidak akan melakukan kecurangan seperti yang telah di spesifikasikan Aamiin.

-----

## Dokumentasi

[Demo Program](https://youtu.be/_R622633czc)

## Desain dan Alur Program

Program ini dibagi menjadi 5 kelas utama yang saling berinteraksi untuk menjalankan game.

### Struktur Kelas Utama

  * **`App.java`**: Kelas utama (`main`) yang berfungsi sebagai *entry point*. Bertugas membuat `JFrame` dan menginisialisasi `Logic` dan `View`, lalu menghubungkan keduanya.
  * **`Logic.java`**: Kelas "otak" dari game. Bertanggung jawab atas semua state dan logika.
      * Mengimplementasikan `ActionListener` untuk `gameLoop` (meng-update game setiap 1/60 detik).
      * Mengimplementasikan `KeyListener` untuk input pemain (Spasi untuk lompat dan 'R' untuk restart).
      * Mengelola semua objek game (`Player` dan `ArrayList<Pipe>`).
      * Menangani semua perhitungan fisika, *spawning* pipa, dan deteksi tabrakan.
  * **`View.java`**: Kelas yang me-render semua elemen grafis.
      * Merupakan turunan `JPanel` dan di-override method `paintComponent`-nya.
      * Menggambar `Player` dan semua `Pipe` di dalam `ArrayList` berdasarkan data yang diambil dari `Logic`.
      * Menggambar UI "Game Over" saat game berhenti.
  * **`Player.java`**: Kelas data (POJO) yang menyimpan state burung (posisi x, y, ukuran, gambar, dan `velocityY`).
  * **`Pipe.java`**: Kelas data (POJO) yang menyimpan state pipa (posisi x, y, ukuran, gambar, dan status `passed` untuk skor).

-----

### Implementasi Spesifikasi Wajib

Semua fungsionalitas wajib diimplementasikan di dalam kelas `Logic.java`.

1.  **Game Over (Tabrakan & Jatuh)**

      * Sebuah variabel `boolean gameOver` digunakan untuk melacak status permainan.
      * Logika ini ditempatkan di dalam method `move()`, yang dipanggil oleh `gameLoop`.
      * **Deteksi Jatuh**: `gameOver` akan menjadi `true` jika `player.getPosY()` menyentuh batas bawah `JFrame`.
      * **Deteksi Tabrakan**: Di dalam *loop* yang menggerakkan pipa, program melakukan pengecekan *bounding box* (tabrakan antar persegi) antara `Player` dan setiap `Pipe`. Jika bersentuhan, `gameOver` menjadi `true`.
      * Saat `gameOver` bernilai `true`, `gameLoop` dan `pipesCooldown` (timer untuk spawn pipa) akan dihentikan menggunakan method `.stop()`.

2.  **Restart Game (Tombol 'R')**

      * Logika ini berada di dalam method `keyPressed()` di `Logic.java`.
      * Program akan mengecek: `if (e.getKeyCode() == KeyEvent.VK_R && gameOver)`.
      * Jika kondisi terpenuhi (game sudah berakhir dan pemain menekan 'R'), sebuah method `restartGame()` akan dipanggil.
      * `restartGame()` bertugas me-reset posisi pemain ke awal, mengosongkan `ArrayList<Pipe>`, me-reset skor, dan memulai ulang `gameLoop` serta `pipesCooldown`.

3.  **Sistem Skor (JLabel & +1 Poin)**

      * **Tampilan Skor**: Sebuah `JLabel` untuk skor diinisialisasi di dalam constructor `Logic.java`. `App.java` kemudian mengambil `JLabel` ini dan menambahkannya ke `JFrame` menggunakan `BorderLayout.NORTH`, sehingga skor selalu terlihat di atas area game.
      * **Penambahan Skor**: Di dalam method `move()`, program mengecek setiap pipa. Jika sebuah pipa belum terlewati (`!pipe.isPassed()`) dan posisi X-nya baru saja berhasil dilewati oleh pemain (`pipe.getPosX() < player.getPosX()`), maka skor bertambah `+1`. Pipa tersebut kemudian ditandai `setPassed(true)` agar tidak dihitung dua kali, dan `JLabel` di-update dengan skor baru.

### (Opsional) Implementasi Spesifikasi Bonus

  * Sebuah `JFrame` atau `JPanel` baru (misal `MainMenu.java`) dibuat untuk menampilkan menu.
  * `App.java` diubah untuk menampilkan `MainMenu` terlebih dahulu sebelum menginisialisasi `Logic` dan `View`.
  * Tombol "Play" pada menu akan menutup `JFrame` menu dan membuka `JFrame` game.
  * Tombol "Exit" akan menjalankan `System.exit(0)` untuk menutup program.
