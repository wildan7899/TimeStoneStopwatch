<div align="center">

<img src="docs/header-banner.svg" alt="Time Stone - Doctor Strange Stopwatch Banner" width="100%" />

<br />

![Java](https://img.shields.io/badge/Java-Swing_GUI-10B981?style=for-the-badge&logo=openjdk&logoColor=white)
![PBO](https://img.shields.io/badge/Mata_Kuliah-PBO_3D-D4AF37?style=for-the-badge&logoColor=black)
![Dependencies](https://img.shields.io/badge/Library-JDK_Standar-0F2018?style=for-the-badge)
![Status](https://img.shields.io/badge/Build-0_Warning-34D399?style=for-the-badge)

<p>
  <b>Aplikasi desktop stopwatch sederhana berbasis Java Swing dengan tema Doctor Strange</b><br/>
  Menggunakan kombinasi warna hitam obsidian, hijau emerald, dan aksen emas dengan sintaks Java dasar yang mudah dipahami.
</p>

</div>

<img src="docs/divider.svg" width="100%" alt="" />

## Identitas Mahasiswa

| Informasi | Detail |
| :--- | :--- |
| **Nama** | Wildan Afandika |
| **NIM** | `F1D02510141` |
| **Kelas** | 3D |
| **Mata Kuliah** | Pemrograman Berorientasi Objek (PBO) |

<img src="docs/divider.svg" width="100%" alt="" />

## Tampilan Aplikasi (Screenshot Asli)

<div align="center">
  <img src="docs/screenshot-app.png" alt="Screenshot Time Stone Stopwatch" width="600" />
  <br />
  <sub><i>Tampilan aktual aplikasi Time Stone — Doctor Strange Stopwatch saat berjalan (status RUNNING).</i></sub>
</div>

<img src="docs/divider.svg" width="100%" alt="" />

## Fitur Utama

- **Start** — memulai penghitungan waktu dari `00:00:00.00`.
- **Pause** — menghentikan sementara stopwatch tanpa mereset angka.
- **Resume** — melanjutkan stopwatch dari waktu terakhir saat dijeda.
- **Reset** — mengembalikan waktu ke `00:00:00.00` dan status ke `READY`.
- **Format `HH:mm:ss.SS`** — dihitung lewat variabel dasar (`jam`, `menit`, `detik`, `seperseratusDetik`) yang diperbarui oleh `javax.swing.Timer` tiap 10 ms.
- **Indikator Status Otomatis** — menampilkan `READY`, `RUNNING`, atau `PAUSED` dan mengatur tombol aktif/nonaktif secara otomatis.

<img src="docs/divider.svg" width="100%" alt="" />

## Lima Komponen Utama GUI (Class & Interface)

Ringkasan 5 komponen utama Java Swing yang diterapkan pada proyek ini:

| No | Kategori Komponen | Class / Interface | File Implementasi |
| :---: | :--- | :--- | :--- |
| 1 | **Top-level Container Class** | `JFrame` | [`src/StopwatchFrame.java`](src/StopwatchFrame.java) |
| 2 | **Intermediate Container Class** | `JPanel` | [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |
| 3 | **Atomic Component Class** | `JLabel`, `JButton` | [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |
| 4 | **Layout Classes** | `BorderLayout`, `GridLayout`, `FlowLayout` | [`src/StopwatchFrame.java`](src/StopwatchFrame.java), [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |
| 5 | **Event Listener** | `ActionListener` (`@Override actionPerformed`) | [`src/StopwatchPanel.java`](src/StopwatchPanel.java) |

<details open>
<summary><b>1. Top-level Container Class — <code>javax.swing.JFrame</code></b></summary>

`StopwatchFrame` mewarisi `JFrame` sebagai jendela utama aplikasi yang menampung `StopwatchPanel`, mengatur ukuran minimum, posisi tengah layar, serta menghentikan timer saat jendela ditutup.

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
</details>

<details>
<summary><b>2. Intermediate Container Class — <code>javax.swing.JPanel</code></b></summary>

`StopwatchPanel`, `panelAtas`, `panelTengah`, `panelBawah`, dan `panelTombol` menggunakan `JPanel` untuk mengelompokkan komponen header, kotak waktu berbingkai emas-emerald, serta panel tombol bawah.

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
</details>

<details>
<summary><b>3. Atomic Component Class — <code>JLabel</code> &amp; <code>JButton</code></b></summary>

`JLabel` (`labelWaktu`, `labelStatus`, `labelJudul`, `labelSubjudul`) menampilkan teks waktu dan status, sedangkan `JButton` (`tombolStart`, `tombolPause`, `tombolResume`, `tombolReset`) menerima klik pengguna.

```java
// src/StopwatchPanel.java
private final JLabel labelWaktu = new JLabel("00:00:00.00", SwingConstants.CENTER);
private final JLabel labelStatus = new JLabel("READY", SwingConstants.CENTER);
private final JButton tombolStart = new JButton("Start");
private final JButton tombolPause = new JButton("Pause");
private final JButton tombolResume = new JButton("Resume");
private final JButton tombolReset = new JButton("Reset");
```
</details>

<details>
<summary><b>4. Layout Classes — <code>BorderLayout</code>, <code>GridLayout</code>, &amp; <code>FlowLayout</code></b></summary>

`BorderLayout` membagi area atas, tengah, dan bawah; `GridLayout` menata 2 baris teks serta 4 tombol berukuran sama rata; `FlowLayout` memusatkan barisan tombol di bagian bawah.

```java
// src/StopwatchPanel.java
setLayout(new BorderLayout(0, 16));
add(panelAtas, BorderLayout.NORTH);
add(panelTengah, BorderLayout.CENTER);
add(panelBawah, BorderLayout.SOUTH);

JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 6));
JPanel panelTombol = new JPanel(new GridLayout(1, 4, 12, 0));
```
</details>

<details>
<summary><b>5. Event Listener — <code>ActionListener</code> (<code>@Override actionPerformed</code>)</b></summary>

Setiap tombol dan `javax.swing.Timer` mendaftarkan `ActionListener` dengan `@Override public void actionPerformed(ActionEvent e)` secara langsung tanpa lambda.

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
</details>

<img src="docs/divider.svg" width="100%" alt="" />

## Struktur Proyek

```text
TimeStoneStopwatch/
├── src/
│   ├── Main.java               # Entry point aplikasi (SwingUtilities.invokeLater)
│   ├── StopwatchFrame.java     # Top-level Container (JFrame)
│   ├── StopwatchPanel.java     # Tampilan GUI, layout, tombol, Timer, dan ActionListener
│   └── Stopwatch.java          # Logika hitungan waktu dan status stopwatch
├── docs/
│   ├── header-banner.svg       # Banner animasi SVG bertema Time Stone
│   ├── divider.svg             # Garis pemisah animasi SVG
│   └── screenshot-app.png      # Screenshot asli aplikasi
├── .gitignore
└── README.md
```

<img src="docs/divider.svg" width="100%" alt="" />

## Cara Menjalankan

Pastikan Java Development Kit (JDK) sudah terpasang di komputer.

```powershell
# Windows (PowerShell)
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -encoding UTF-8 -d out src\*.java
java -cp out Main
```

```bash
# Linux / macOS (Bash)
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

<div align="center">
  <img src="docs/divider.svg" width="100%" alt="" />
  <sub>Time Stone — Doctor Strange Stopwatch • Dibuat dengan Java Swing</sub>
</div>
