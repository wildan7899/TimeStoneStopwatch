import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.border.Border;

// Intermediate Container Class: JPanel sebagai wadah isi tampilan stopwatch
public final class StopwatchPanel extends JPanel {

    // Penanda versi class bawaan Java supaya tidak muncul peringatan kuning
    private static final long serialVersionUID = 1L;

    // Warna tema Doctor Strange: hitam, hijau emerald, dan emas
    private static final Color WARNA_LATAR = new Color(9, 13, 11);
    private static final Color WARNA_KOTAK = new Color(15, 32, 24);
    private static final Color WARNA_HIJAU = new Color(16, 133, 88);
    private static final Color WARNA_HIJAU_TERANG = new Color(52, 211, 153);
    private static final Color WARNA_EMAS = new Color(212, 175, 55);
    private static final Color WARNA_TOMBOL_GELAP = new Color(20, 38, 30);
    private static final Color WARNA_TOMBOL_MATI = new Color(30, 38, 34);
    private static final Color WARNA_TEKS_ABU = new Color(148, 163, 158);

    private final transient Stopwatch stopwatch;
    private final Timer timer;

    // Atomic Component Class: JLabel untuk teks dan JButton untuk tombol
    private final JLabel labelWaktu = new JLabel("00:00:00.00", SwingConstants.CENTER);
    private final JLabel labelStatus = new JLabel("READY", SwingConstants.CENTER);
    private final JButton tombolStart = new JButton("Start");
    private final JButton tombolPause = new JButton("Pause");
    private final JButton tombolResume = new JButton("Resume");
    private final JButton tombolReset = new JButton("Reset");

    public StopwatchPanel(Stopwatch stopwatch) {
        this.stopwatch = stopwatch;

        // Timer otomatis memanggil actionPerformed setiap 10 milidetik
        this.timer = new Timer(10, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopwatch.tambahWaktu();
                labelWaktu.setText(stopwatch.ambilTeksWaktu());
            }
        });

        // Layout Class 1: BorderLayout membagi area atas, tengah, dan bawah
        setLayout(new BorderLayout(0, 16));
        setBackground(WARNA_LATAR);
        setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // Bagian atas: judul dan subjudul disusun 2 baris dengan GridLayout
        JPanel panelAtas = new JPanel(new GridLayout(2, 1, 0, 4));
        panelAtas.setOpaque(false); // Transparan supaya warna latar hitam terlihat

        JLabel labelJudul = new JLabel("TIME STONE", SwingConstants.CENTER);
        labelJudul.setFont(new Font("Serif", Font.BOLD, 28));
        labelJudul.setForeground(WARNA_EMAS);

        JLabel labelSubjudul = new JLabel("Doctor Strange Stopwatch", SwingConstants.CENTER);
        labelSubjudul.setFont(new Font("SansSerif", Font.PLAIN, 13));
        labelSubjudul.setForeground(WARNA_TEKS_ABU);

        panelAtas.add(labelJudul);
        panelAtas.add(labelSubjudul);

        // Bagian tengah: kotak waktu dan status dengan garis emas dan hijau
        JPanel panelTengah = new JPanel(new GridLayout(2, 1, 0, 8));
        panelTengah.setBackground(WARNA_KOTAK);

        Border garisEmas = BorderFactory.createLineBorder(WARNA_EMAS, 2);
        Border garisHijau = BorderFactory.createLineBorder(WARNA_HIJAU_TERANG, 1);
        Border jarakGaris = BorderFactory.createEmptyBorder(6, 6, 6, 6);
        Border bingkaiDalam = BorderFactory.createCompoundBorder(jarakGaris, garisHijau);
        panelTengah.setBorder(BorderFactory.createCompoundBorder(garisEmas, bingkaiDalam));

        labelWaktu.setFont(new Font("Monospaced", Font.BOLD, 44));
        labelWaktu.setForeground(Color.WHITE);

        labelStatus.setFont(new Font("SansSerif", Font.BOLD, 14));
        labelStatus.setForeground(WARNA_TEKS_ABU);

        panelTengah.add(labelWaktu);
        panelTengah.add(labelStatus);

        // Bagian bawah: FlowLayout membuat deretan tombol tetap di tengah
        JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 6));
        panelBawah.setOpaque(false);

        // Layout Class 2: GridLayout membuat ukuran 4 tombol sama rata
        JPanel panelTombol = new JPanel(new GridLayout(1, 4, 12, 0));
        panelTombol.setOpaque(false);

        siapkanTombol(tombolStart);
        siapkanTombol(tombolPause);
        siapkanTombol(tombolResume);
        siapkanTombol(tombolReset);

        panelTombol.add(tombolStart);
        panelTombol.add(tombolPause);
        panelTombol.add(tombolResume);
        panelTombol.add(tombolReset);
        panelBawah.add(panelTombol);

        // Event Listener: setiap tombol pakai ActionListener dengan override actionPerformed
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

        tombolResume.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopwatch.resume();
                if (!timer.isRunning()) {
                    timer.start();
                }
                updateTampilan();
            }
        });

        tombolReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.stop();
                stopwatch.reset();
                updateTampilan();
            }
        });

        add(panelAtas, BorderLayout.NORTH);
        add(panelTengah, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);

        updateTampilan();
    }

    private void siapkanTombol(JButton tombol) {
        tombol.setFont(new Font("SansSerif", Font.BOLD, 13));
        tombol.setFocusPainted(false); // Menghilangkan garis kotak tipis saat tombol diklik
        tombol.setOpaque(true); // Memastikan warna latar tombol tampil penuh
        tombol.setPreferredSize(new Dimension(110, 38));
    }

    private void warnaiTombol(JButton tombol, boolean tombolUtama) {
        if (!tombol.isEnabled()) {
            tombol.setBackground(WARNA_TOMBOL_MATI);
            tombol.setForeground(WARNA_TEKS_ABU);
            tombol.setBorder(BorderFactory.createLineBorder(new Color(50, 60, 56), 1));
        } else if (tombolUtama) {
            tombol.setBackground(WARNA_HIJAU);
            tombol.setForeground(Color.WHITE);
            tombol.setBorder(BorderFactory.createLineBorder(WARNA_HIJAU_TERANG, 1));
        } else {
            tombol.setBackground(WARNA_TOMBOL_GELAP);
            tombol.setForeground(WARNA_EMAS);
            tombol.setBorder(BorderFactory.createLineBorder(WARNA_EMAS, 1));
        }
    }

    // Menyamakan tulisan waktu, warna status, dan tombol aktif/nonaktif dengan kondisi stopwatch
    public void updateTampilan() {
        labelWaktu.setText(stopwatch.ambilTeksWaktu());
        labelStatus.setText(stopwatch.ambilStatus());

        if (stopwatch.sedangBerjalan()) {
            labelStatus.setForeground(WARNA_HIJAU_TERANG);
        } else if (stopwatch.sedangDijeda()) {
            labelStatus.setForeground(WARNA_EMAS);
        } else {
            labelStatus.setForeground(WARNA_TEKS_ABU);
        }

        tombolStart.setEnabled(!stopwatch.sedangBerjalan() && !stopwatch.sedangDijeda());
        tombolPause.setEnabled(stopwatch.sedangBerjalan());
        tombolResume.setEnabled(stopwatch.sedangDijeda());
        tombolReset.setEnabled(stopwatch.sedangBerjalan() || stopwatch.sedangDijeda() || !stopwatch.waktuMasihNol());

        warnaiTombol(tombolStart, true);
        warnaiTombol(tombolPause, false);
        warnaiTombol(tombolResume, true);
        warnaiTombol(tombolReset, false);
    }

    public void hentikanTimer() {
        timer.stop();
    }
}
