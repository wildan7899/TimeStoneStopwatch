<p align="center">
  <img src="assets/banner.svg" alt="Time Stone - Doctor Strange Stopwatch" width="100%" />
</p>

# Time Stone — Doctor Strange Stopwatch

Aplikasi desktop stopwatch sederhana berbasis **Java Swing** dengan tema **Doctor Strange** (kombinasi warna hitam, hijau emerald, dan aksen emas). Aplikasi ini dibuat menggunakan sintaks Java dasar dan konsep Pemrograman Berorientasi Objek (PBO) yang mudah dipahami serta dijelaskan saat presentasi.

---

## Identitas Mahasiswa

| Informasi | Keterangan |
| :--- | :--- |
| **Nama** | Wildan Afandika |
| **NIM** | F1D02510141 |
| **Kelas** | 3D |
| **Mata Kuliah** | Pemrograman Berorientasi Objek (PBO) |

---

## Demo Aplikasi (Animated Preview)

Rekaman langsung dari aplikasi Java Swing saat dijalankan: kondisi awal (`READY`), menekan **Start**, stopwatch berjalan (`RUNNING`), menekan **Pause** (`PAUSED`), menekan **Resume**, lalu menekan **Reset** kembali ke `00:00:00.00`.

<p align="center">
  <img src="assets/demo.gif" alt="Demo Animasi Time Stone Stopwatch" width="560" />
</p>

---

## Screenshot Statis

Dokumentasi tampilan statis aplikasi saat stopwatch sedang berjalan:

<p align="center">
  <img src="assets/screenshot.png" alt="Screenshot Statis Time Stone Stopwatch" width="560" />
</p>

---

## Fitur Utama

- **Start**: Memulai penghitungan waktu dari `00:00:00.00`.
- **Pause**: Menghentikan sementara stopwatch tanpa mereset angka.
- **Resume**: Melanjutkan stopwatch dari waktu terakhir saat dijeda.
- **Reset**: Mengembalikan waktu ke `00:00:00.00` dan status ke `READY`.
- **Format `HH:mm:ss.SS`**: Menggunakan variabel sederhana (`jam`, `menit`, `detik`, `seperseratusDetik`) yang diperbarui oleh `javax.swing.Timer` setiap 10 milidetik.
- **Indikator Status**: Menampilkan status `READY`, `RUNNING`, atau `PAUSED` dan mengatur tombol aktif/nonaktif secara otomatis.

---

## Lima Komponen Utama GUI yang Digunakan

| No | Kategori Komponen | Class / Interface | Lokasi File |
| :---: | :--- | :--- | :--- |
| 1 | Top-level Container Class | `JFrame` | [`src/StopwatchFrame.java`](src/StopwatchFrame.java) |
| 2 | Intermediate Container Class | `JPanel` | [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |
| 3 | Atomic Component Class | `JLabel`, `JButton` | [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |
| 4 | Layout Classes | `BorderLayout`, `GridLayout`, `FlowLayout` | [`src/StopwatchFrame.java`](src/StopwatchFrame.java), [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |
| 5 | Event Listener | `ActionListener` (`@Override actionPerformed`) | [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |

### 1. Top-level Container Class (`javax.swing.JFrame`)

`StopwatchFrame` mewarisi `JFrame` sebagai jendela utama aplikasi yang menampung `StopwatchPanel`, mengatur ukuran jendela, posisi tengah layar, serta menghentikan timer saat jendela ditutup.

```java
// src/StopwatchFrame.java
public final class StopwatchFrame extends JFrame {
    public StopwatchFrame(Stopwatch stopwatch) {
        setTitle("Time Stone - Doctor Strange Stopwatch");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(580, 420);
        setMinimumSize(new Dimension(520, 380));
        setLocationRelativeTo(null);
    }
}
```

### 2. Intermediate Container Class (`javax.swing.JPanel`)

`StopwatchPanel`, `panelAtas`, `panelTengah`, `panelBawah`, dan `panelTombol` menggunakan `JPanel` untuk mengelompokkan judul, kotak waktu berbingkai emas-emerald, serta panel tombol di bagian bawah.

```java
// src/StopwatchPanel.java
JPanel panelTengah = new JPanel(new GridLayout(2, 1, 0, 8));
panelTengah.setBackground(WARNA_KOTAK);

Border garisEmas = BorderFactory.createLineBorder(WARNA_EMAS, 2);
Border garisHijau = BorderFactory.createLineBorder(WARNA_HIJAU_TERANG, 1);
Border jarakGaris = BorderFactory.createEmptyBorder(6, 6, 6, 6);
Border bingkaiDalam = BorderFactory.createCompoundBorder(jarakGaris, garisHijau);
panelTengah.setBorder(BorderFactory.createCompoundBorder(garisEmas, bingkaiDalam));
```

### 3. Atomic Component Class (`javax.swing.JLabel` dan `javax.swing.JButton`)

`JLabel` menampilkan teks judul, angka stopwatch, dan status; `JButton` menerima klik pengguna untuk mengontrol stopwatch.

```java
// src/StopwatchPanel.java
private final JLabel labelWaktu = new JLabel("00:00:00.00", SwingConstants.CENTER);
private final JLabel labelStatus = new JLabel("READY", SwingConstants.CENTER);
private final JButton tombolStart = new JButton("Start");
private final JButton tombolPause = new JButton("Pause");
private final JButton tombolResume = new JButton("Resume");
private final JButton tombolReset = new JButton("Reset");
```

### 4. Layout Classes (`BorderLayout`, `GridLayout`, dan `FlowLayout`)

`BorderLayout` membagi panel atas, tengah, dan bawah; `GridLayout` menyusun baris teks serta 4 tombol dengan ukuran seragam; `FlowLayout` memusatkan barisan tombol di bagian bawah.

```java
// src/StopwatchPanel.java
setLayout(new BorderLayout(0, 16));
add(panelAtas, BorderLayout.NORTH);
add(panelTengah, BorderLayout.CENTER);
add(panelBawah, BorderLayout.SOUTH);

JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 6));
JPanel panelTombol = new JPanel(new GridLayout(1, 4, 12, 0));
```

### 5. Event Listener (`ActionListener` dengan `@Override actionPerformed`)

Setiap tombol (`Start`, `Pause`, `Resume`, `Reset`) dan `javax.swing.Timer` menggunakan `ActionListener` dengan override method `actionPerformed(ActionEvent e)` secara langsung.

```java
// src/StopwatchPanel.java
tombolStart.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        stopwatch.start();
        if (!timer.isRunning()) {
            timer.start();
        }
        updateTampilan();
    }
});

tombolPause.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        stopwatch.pause();
        timer.stop();
        updateTampilan();
    }
});
```

---

## Struktur Proyek

```text
TimeStoneStopwatch/
├── src/
│   ├── Main.java               # Entry point aplikasi (SwingUtilities.invokeLater)
│   ├── StopwatchFrame.java     # Top-level Container (JFrame)
│   ├── StopwatchPanel.java     # Tampilan GUI, layout, tombol, Timer, dan ActionListener
│   └── Stopwatch.java          # Logika hitungan waktu dan status stopwatch
├── assets/
│   ├── banner.svg              # Banner animasi SVG tema Doctor Strange
│   ├── demo.gif                # Rekaman animasi penggunaan aplikasi nyata
│   └── screenshot.png          # Screenshot statis aplikasi
├── .gitignore
└── README.md
```

---

## Cara Menjalankan Aplikasi

Pastikan Java Development Kit (JDK) sudah terpasang.

### Windows (PowerShell)
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -encoding UTF-8 -d out src\*.java
java -cp out Main
```

### Linux / macOS (Bash)
```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```
