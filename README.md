<p align="center">
  <img src="assets/banner.svg?v=2" alt="Time Stone - Doctor Strange Stopwatch" width="100%" />
</p>

Aplikasi stopwatch desktop sederhana yang dibuat menggunakan **Java Swing** untuk tugas eksplorasi GUI mata kuliah Pemrograman Berorientasi Objek (PBO). Tampilannya mengambil tema Doctor Strange dengan warna hitam, hijau emerald, dan emas.

## Identitas Mahasiswa

| Informasi | Keterangan |
| :--- | :--- |
| **Nama** | Wildan Afandika |
| **NIM** | F1D02510141 |
| **Kelas** | 3D |
| **Mata Kuliah** | Pemrograman Berorientasi Objek (PBO) |

## Demo dan Screenshot

Preview saat tombol **Start**, **Pause**, **Resume**, dan **Reset** digunakan:

<p align="center">
  <img src="assets/demo.gif" alt="Demo Time Stone Stopwatch" width="540" />
</p>

Screenshot statis saat stopwatch sedang berjalan:

<p align="center">
  <img src="assets/screenshot.png" alt="Screenshot Time Stone Stopwatch" width="540" />
</p>

## Fitur

- **Start**: memulai hitungan waktu dari `00:00:00.00`.
- **Pause**: menjeda stopwatch sementara.
- **Resume**: melanjutkan stopwatch dari waktu terakhir.
- **Reset**: mengembalikan waktu ke nol dan status ke `READY`.
- **Status dan Format Waktu**: menampilkan waktu `HH:mm:ss.SS` serta status `READY`, `RUNNING`, atau `PAUSED` secara otomatis.

## Lima Komponen Utama GUI

| No | Komponen GUI | Class / Interface | File |
| :---: | :--- | :--- | :--- |
| 1 | Top-level Container Class | `JFrame` | [`src/StopwatchFrame.java`](src/StopwatchFrame.java) |
| 2 | Intermediate Container Class | `JPanel` | [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |
| 3 | Atomic Component Class | `JLabel`, `JButton` | [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |
| 4 | Layout Classes | `BorderLayout`, `GridLayout`, `FlowLayout` | [`src/StopwatchFrame.java`](src/StopwatchFrame.java), [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |
| 5 | Event Listener | `ActionListener` (`@Override actionPerformed`) | [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |

### 1. Top-level Container Class (`JFrame`)

`StopwatchFrame` mewarisi `JFrame` sebagai jendela utama aplikasi yang menampung `StopwatchPanel` dan menghentikan timer saat jendela ditutup.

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

### 2. Intermediate Container Class (`JPanel`)

`StopwatchPanel`, `panelAtas`, `panelTengah`, `panelBawah`, dan `panelTombol` memakai `JPanel` untuk mengelompokkan bagian judul, kotak waktu, dan barisan tombol.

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

### 3. Atomic Component Class (`JLabel` dan `JButton`)

`JLabel` digunakan untuk menampilkan judul, waktu, dan status. `JButton` digunakan untuk tombol kontrol stopwatch.

```java
// src/StopwatchPanel.java
private final JLabel labelWaktu = new JLabel("00:00:00.00", SwingConstants.CENTER);
private final JLabel labelStatus = new JLabel("READY", SwingConstants.CENTER);
private final JButton tombolStart = new JButton("Start");
private final JButton tombolPause = new JButton("Pause");
private final JButton tombolResume = new JButton("Resume");
private final JButton tombolReset = new JButton("Reset");
```

### 4. Layout Classes (`BorderLayout`, `GridLayout`, `FlowLayout`)

`BorderLayout` membagi area atas, tengah, dan bawah. `GridLayout` menyusun baris teks dan 4 tombol dengan ukuran sama rata. `FlowLayout` memusatkan grup tombol di bagian bawah.

```java
// src/StopwatchPanel.java
setLayout(new BorderLayout(0, 16));
add(panelAtas, BorderLayout.NORTH);
add(panelTengah, BorderLayout.CENTER);
add(panelBawah, BorderLayout.SOUTH);

JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 6));
JPanel panelTombol = new JPanel(new GridLayout(1, 4, 12, 0));
```

### 5. Event Listener (`ActionListener`)

Setiap tombol (`Start`, `Pause`, `Resume`, `Reset`) dan `javax.swing.Timer` menggunakan `ActionListener` dengan override method `actionPerformed(ActionEvent e)`.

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

## Struktur Proyek

```text
TimeStoneStopwatch/
├── src/
│   ├── Main.java               # Titik awal untuk menjalankan aplikasi
│   ├── StopwatchFrame.java     # Jendela utama (JFrame)
│   ├── StopwatchPanel.java     # Tampilan stopwatch, layout, tombol, dan ActionListener
│   └── Stopwatch.java          # Hitungan waktu dan status stopwatch
├── assets/
│   ├── banner.svg              # Banner animasi tema Doctor Strange
│   ├── demo.gif                # Demo animasi aplikasi
│   └── screenshot.png          # Screenshot aplikasi
├── .gitignore
└── README.md
```

## Cara Menjalankan

Pastikan JDK sudah terpasang, lalu jalankan perintah berikut dari folder proyek.

**Windows (PowerShell):**
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -encoding UTF-8 -d out src\*.java
java -cp out Main
```

**Linux / macOS (Bash):**
```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```
