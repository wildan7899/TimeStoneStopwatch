# Time Stone — Doctor Strange Stopwatch (Java Swing)

Aplikasi desktop stopwatch sederhana berbasis **Java Swing** dengan tema **Doctor Strange** (kombinasi warna hitam, hijau emerald, dan aksen emas). Dibangun dengan sintaks Java dasar dan konsep PBO yang mudah dipahami serta dijelaskan saat presentasi.

Proyek ini dibuat untuk memenuhi tugas eksplorasi GUI mata kuliah **Pemrograman Berorientasi Objek (PBO)**.

---

## 1. Identitas Mahasiswa

- **Nama** : Wildan Afandika
- **NIM** : F1D02510141
- **Kelas** : 3D
- **Mata Kuliah** : Pemrograman Berorientasi Objek (PBO)

---

## 2. Fitur Aplikasi

- **Start**: Memulai penghitungan waktu dari `00:00:00.00`.
- **Pause**: Menghentikan sementara stopwatch tanpa mereset waktu.
- **Resume**: Melanjutkan stopwatch dari waktu terakhir saat dijeda.
- **Reset**: Mengembalikan waktu ke `00:00:00.00` dan status ke `READY`.
- **Format Waktu `HH:mm:ss.SS`**: Dihitung menggunakan variabel sederhana (`jam`, `menit`, `detik`, `seperseratusDetik`) yang diperbarui oleh `javax.swing.Timer` setiap 10 ms.
- **Indikator Status**: Menampilkan status stopwatch (`READY`, `RUNNING`, `PAUSED`) dan otomatis mengatur tombol yang aktif/nonaktif.

---

## 3. Struktur Proyek

```text
TimeStoneStopwatch/
├── src/
│   ├── Main.java               # Entry point aplikasi (SwingUtilities.invokeLater)
│   ├── StopwatchFrame.java     # Top-level Container (JFrame) jendela utama
│   ├── StopwatchPanel.java     # Tampilan GUI, layout, tombol, Timer, dan ActionListener
│   └── Stopwatch.java          # Logika penghitungan waktu dan status stopwatch
├── docs/
│   └── screenshot-app.png      # Screenshot asli aplikasi saat dijalankan
├── .gitignore
└── README.md
```

---

## 4. Lima Komponen Utama GUI yang Digunakan

### 4.1 Top-level Container Class
- **Class**: `javax.swing.JFrame`
- **Fungsi**: Jendela utama aplikasi yang menampung panel stopwatch, mengatur judul, ukuran minimum, dan menghentikan timer saat jendela ditutup.
- **Lokasi File**: [`src/StopwatchFrame.java`](src/StopwatchFrame.java)
- **Potongan Kode Aktual**:
```java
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
- **Penerapan**: `StopwatchFrame` mewarisi `JFrame` dan menempatkan `StopwatchPanel` pada bagian `BorderLayout.CENTER`.

---

### 4.2 Intermediate Container Class
- **Class**: `javax.swing.JPanel`
- **Fungsi**: Mengelompokkan komponen-komponen GUI (header judul, panel waktu di tengah, dan panel tombol di bawah) agar tata letak rapi.
- **Lokasi File**: [`src/StopwatchPanel.java`](src/StopwatchPanel.java)
- **Potongan Kode Aktual**:
```java
JPanel panelTengah = new JPanel(new GridLayout(2, 1, 0, 8));
panelTengah.setBackground(WARNA_KOTAK);

Border garisEmas = BorderFactory.createLineBorder(WARNA_EMAS, 2);
Border garisHijau = BorderFactory.createLineBorder(WARNA_HIJAU_TERANG, 1);
Border jarakGaris = BorderFactory.createEmptyBorder(6, 6, 6, 6);
Border bingkaiDalam = BorderFactory.createCompoundBorder(jarakGaris, garisHijau);
panelTengah.setBorder(BorderFactory.createCompoundBorder(garisEmas, bingkaiDalam));
```
- **Penerapan**: `StopwatchPanel`, `panelAtas`, `panelTengah`, `panelBawah`, dan `panelTombol` semuanya menggunakan `JPanel` standar Java Swing.

---

### 4.3 Atomic Component Class
- **Class**: `javax.swing.JLabel` dan `javax.swing.JButton`
- **Fungsi**: `JLabel` menampilkan judul, subjudul, angka waktu `HH:mm:ss.SS`, dan status; `JButton` menerima klik pengguna untuk mengontrol stopwatch.
- **Lokasi File**: [`src/StopwatchPanel.java`](src/StopwatchPanel.java)
- **Potongan Kode Aktual**:
```java
private final JLabel labelWaktu = new JLabel("00:00:00.00", SwingConstants.CENTER);
private final JLabel labelStatus = new JLabel("READY", SwingConstants.CENTER);
private final JButton tombolStart = new JButton("Start");
private final JButton tombolPause = new JButton("Pause");
private final JButton tombolResume = new JButton("Resume");
private final JButton tombolReset = new JButton("Reset");
```
- **Penerapan**: `labelWaktu` dan `labelStatus` berada di tengah kotak berbingkai emas-emerald, sedangkan 4 `JButton` (`Start`, `Pause`, `Resume`, `Reset`) mengendalikan state stopwatch.

---

### 4.4 Layout Classes
- **Class**: `java.awt.BorderLayout`, `java.awt.GridLayout`, dan `java.awt.FlowLayout`
- **Fungsi**: Menata posisi komponen secara otomatis tanpa koordinat manual agar tetap rapi ketika ukuran jendela diubah.
- **Lokasi File**: [`src/StopwatchFrame.java`](src/StopwatchFrame.java) dan [`src/StopwatchPanel.java`](src/StopwatchPanel.java)
- **Potongan Kode Aktual**:
```java
// BorderLayout pada StopwatchPanel
setLayout(new BorderLayout(0, 16));
add(panelAtas, BorderLayout.NORTH);
add(panelTengah, BorderLayout.CENTER);
add(panelBawah, BorderLayout.SOUTH);

// FlowLayout membungkus GridLayout 4 tombol
JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 6));
JPanel panelTombol = new JPanel(new GridLayout(1, 4, 12, 0));
```
- **Penerapan**: `BorderLayout` membagi panel atas, tengah, dan bawah; `GridLayout` menata 2 baris teks dan 4 tombol dengan ukuran seragam; `FlowLayout` memusatkan barisan tombol di bagian bawah.

---

### 4.5 Event Listener
- **Interface**: `java.awt.event.ActionListener` dengan override eksplisit `@Override public void actionPerformed(ActionEvent e)`
- **Fungsi**: Menangani klik pada setiap tombol (`Start`, `Pause`, `Resume`, `Reset`) serta detak `javax.swing.Timer` untuk memperbarui waktu.
- **Lokasi File**: [`src/StopwatchPanel.java`](src/StopwatchPanel.java)
- **Potongan Kode Aktual**:
```java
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
- **Penerapan**: Setiap tombol memiliki `ActionListener` dengan `@Override actionPerformed(ActionEvent e)` secara langsung (tanpa lambda), sehingga alur event mudah dibaca dan dijelaskan.

---

## 5. Cara Menjalankan Aplikasi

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

---

## 6. Screenshot Aplikasi

![Screenshot Time Stone — Doctor Strange Stopwatch](docs/screenshot-app.png)
