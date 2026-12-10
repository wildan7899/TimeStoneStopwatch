# Time Stone — Doctor Strange Stopwatch (Java Swing)

Aplikasi desktop stopwatch sederhana berbasis **Java Swing** dengan tema **Doctor Strange** (terinspirasi dari **Time Stone** dan **Eye of Agamotto**). Menggunakan kombinasi warna hitam obsidian, hijau emerald, dan aksen emas dengan ornamen lingkaran mistis yang digambar menggunakan `Graphics2D`, serta penghitungan waktu presisi tinggi berbasis `System.nanoTime()`.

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
- **Pause**: Menghentikan sementara penghitungan waktu tanpa menghilangkan durasi berjalan.
- **Resume**: Melanjutkan penghitungan waktu dari posisi terakhir saat dijeda.
- **Reset**: Mengembalikan waktu ke `00:00:00.00` dan status ke `READY`.
- **Format Waktu Presisi (`HH:mm:ss.SS`)**: Dihitung menggunakan `System.nanoTime()` sehingga tidak terjadi akumulasi kesalahan interval timer, dengan pembaruan antarmuka non-blocking melalui `javax.swing.Timer`.
- **Ornamen Lingkaran Mistis (`Graphics2D`)**: Cincin konsentris emas & emerald dengan 12 tanda kronometer, geometri mistis, dan busur progres detik berjalan.
- **Indikator Status & Hover Tombol**: Menampilkan status (`READY`, `RUNNING`, `PAUSED`), mengatur state aktif/nonaktif tombol secara otomatis, serta efek hover sederhana.

---

## 3. Struktur Proyek

```text
TimeStoneStopwatch/
├── src/
│   ├── Main.java               # Entry point aplikasi (SwingUtilities.invokeLater)
│   ├── StopwatchFrame.java     # Top-level Container (JFrame) jendela utama
│   ├── StopwatchPanel.java     # Tampilan GUI, ornamen Graphics2D, layout, dan ActionListener
│   └── Stopwatch.java          # Logika penghitungan waktu berbasis System.nanoTime()
├── docs/
│   └── screenshot-app.png      # Screenshot asli aplikasi saat dijalankan
├── .gitignore
└── README.md
```

---

## 4. Lima Komponen Utama GUI yang Digunakan

### 4.1 Top-level Container Class
- **Class**: `javax.swing.JFrame`
- **Fungsi**: Menyediakan jendela utama aplikasi desktop beserta judul, ukuran minimum, dan penanganan penutupan jendela.
- **Lokasi File**: [`src/StopwatchFrame.java`](src/StopwatchFrame.java)
- **Potongan Kode Aktual**:
```java
public final class StopwatchFrame extends JFrame {
    public StopwatchFrame(Stopwatch stopwatch) {
        setTitle("Time Stone - Doctor Strange Stopwatch");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(620, 560);
        setMinimumSize(new Dimension(540, 500));
        setLocationRelativeTo(null);
    }
}
```
- **Penerapan**: `StopwatchFrame` mewarisi `JFrame` sebagai jendela utama yang menampung `StopwatchPanel` dan memastikan `uiTimer` dihentikan ketika jendela ditutup.

---

### 4.2 Intermediate Container Class
- **Class**: `javax.swing.JPanel`
- **Fungsi**: Mengelompokkan komponen-komponen GUI (header judul, lingkaran dial tengah, dan bar tombol kontrol) agar tampilan modular dan terstruktur.
- **Lokasi File**: [`src/StopwatchPanel.java`](src/StopwatchPanel.java)
- **Potongan Kode Aktual**:
```java
public final class StopwatchPanel extends JPanel implements ActionListener {
    // ...
    private JPanel buildHeaderPanel() {
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 4));
        header.setOpaque(false);
        // ...
        return header;
    }
}
```
- **Penerapan**: `StopwatchPanel`, `MysticDialPanel`, `header`, `wrapper`, dan `buttonGrid` semuanya berbasis `JPanel` untuk memisahkan area judul, tampilan lingkaran Time Stone, dan panel tombol bawah.

---

### 4.3 Atomic Component Class
- **Class**: `javax.swing.JLabel` dan `javax.swing.JButton`
- **Fungsi**: `JLabel` menampilkan teks judul, angka stopwatch `HH:mm:ss.SS`, dan indikator status; `JButton` menerima interaksi klik pengguna untuk mengontrol stopwatch.
- **Lokasi File**: [`src/StopwatchPanel.java`](src/StopwatchPanel.java)
- **Potongan Kode Aktual**:
```java
private final JLabel lblTime = new JLabel("00:00:00.00", SwingConstants.CENTER);
private final JLabel lblStatus = new JLabel("READY", SwingConstants.CENTER);

btnStart = createControlButton("Start", CMD_START, true);
btnPause = createControlButton("Pause", CMD_PAUSE, false);
btnResume = createControlButton("Resume", CMD_RESUME, true);
btnReset = createControlButton("Reset", CMD_RESET, false);
```
- **Penerapan**: `lblTime` dan `lblStatus` ditampilkan di tengah lingkaran mistis, sedangkan empat `JButton` (`Start`, `Pause`, `Resume`, `Reset`) mengendalikan state stopwatch dengan perubahan warna aktif/nonaktif dan efek hover.

---

### 4.4 Layout Classes
- **Class**: `java.awt.BorderLayout`, `java.awt.GridLayout`, dan `java.awt.FlowLayout`
- **Fungsi**: Mengatur tata letak komponen secara otomatis tanpa absolute positioning agar tetap proporsional saat jendela diubah ukurannya.
- **Lokasi File**: [`src/StopwatchFrame.java`](src/StopwatchFrame.java) dan [`src/StopwatchPanel.java`](src/StopwatchPanel.java)
- **Potongan Kode Aktual**:
```java
// BorderLayout pada StopwatchPanel
setLayout(new BorderLayout(0, 8));
add(buildHeaderPanel(), BorderLayout.NORTH);
add(dialPanel, BorderLayout.CENTER);
add(buildControlPanel(), BorderLayout.SOUTH);

// FlowLayout + GridLayout pada panel tombol kontrol
JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
JPanel buttonGrid = new JPanel(new GridLayout(1, 4, 12, 0));
```
- **Penerapan**: `BorderLayout` menempatkan header (`NORTH`), dial lingkaran (`CENTER`), dan tombol kontrol (`SOUTH`); `GridLayout` menata 2 baris header, 2 baris teks tengah, serta 4 tombol berukuran seragam; `FlowLayout` memusatkan grup tombol di bagian bawah.

---

### 4.5 Event Listener
- **Interface**: `java.awt.event.ActionListener` dengan override eksplisit `@Override public void actionPerformed(ActionEvent e)`
- **Fungsi**: Menangani seluruh klik tombol kontrol (`Start`, `Pause`, `Resume`, `Reset`) dan detak `javax.swing.Timer` untuk memperbarui angka waktu dan busur progres secara real-time.
- **Lokasi File**: [`src/StopwatchPanel.java`](src/StopwatchPanel.java)
- **Potongan Kode Aktual**:
```java
@Override
public void actionPerformed(ActionEvent e) {
    String command = e.getActionCommand();
    if (command == null) {
        return;
    }

    switch (command) {
        case CMD_TICK:
            updateTimeDisplay();
            break;
        case CMD_START:
            stopwatch.start();
            if (!uiTimer.isRunning()) {
                uiTimer.start();
            }
            refreshView();
            break;
        case CMD_PAUSE:
            stopwatch.pause();
            uiTimer.stop();
            refreshView();
            break;
        case CMD_RESUME:
            stopwatch.resume();
            if (!uiTimer.isRunning()) {
                uiTimer.start();
            }
            refreshView();
            break;
        case CMD_RESET:
            uiTimer.stop();
            stopwatch.reset();
            refreshView();
            break;
        default:
            break;
    }
}
```
- **Penerapan**: Satu instance `javax.swing.Timer` dan keempat tombol mendaftarkan `StopwatchPanel` sebagai `ActionListener`, memastikan tidak ada timer ganda dan seluruh perubahan state terpusat pada `actionPerformed()`.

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
