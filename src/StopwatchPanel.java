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

// Intermediate Container Class: JPanel
public final class StopwatchPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    // Warna tema Doctor Strange (hitam, hijau emerald, emas)
    private static final Color WARNA_HITAM = new Color(9, 13, 11);
    private static final Color WARNA_KARTU = new Color(15, 32, 24);
    private static final Color WARNA_HIJAU = new Color(16, 133, 88);
    private static final Color WARNA_EMERALD = new Color(52, 211, 153);
    private static final Color WARNA_EMAS = new Color(212, 175, 55);
    private static final Color WARNA_TOMBOL_GELAP = new Color(20, 38, 30);
    private static final Color WARNA_NONAKTIF = new Color(30, 38, 34);
    private static final Color WARNA_ABU = new Color(148, 163, 158);

    private final transient Stopwatch stopwatch;
    private final Timer timer;

    // Atomic Component Class: JLabel dan JButton
    private final JLabel lblWaktu = new JLabel("00:00:00.00", SwingConstants.CENTER);
    private final JLabel lblStatus = new JLabel("READY", SwingConstants.CENTER);
    private final JButton btnStart = new JButton("Start");
    private final JButton btnPause = new JButton("Pause");
    private final JButton btnResume = new JButton("Resume");
    private final JButton btnReset = new JButton("Reset");

    public StopwatchPanel(Stopwatch stopwatch) {
        this.stopwatch = stopwatch;

        // Timer berjalan setiap 10 ms (1/100 detik)
        this.timer = new Timer(10, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopwatch.tambahWaktu();
                lblWaktu.setText(stopwatch.getWaktuFormat());
            }
        });

        // Layout Class 1: BorderLayout
        setLayout(new BorderLayout(0, 16));
        setBackground(WARNA_HITAM);
        setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // Panel atas: judul dan subjudul (GridLayout)
        JPanel panelHeader = new JPanel(new GridLayout(2, 1, 0, 4));
        panelHeader.setOpaque(false);

        JLabel lblJudul = new JLabel("TIME STONE", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Serif", Font.BOLD, 28));
        lblJudul.setForeground(WARNA_EMAS);

        JLabel lblSubjudul = new JLabel("Doctor Strange Stopwatch", SwingConstants.CENTER);
        lblSubjudul.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSubjudul.setForeground(WARNA_ABU);

        panelHeader.add(lblJudul);
        panelHeader.add(lblSubjudul);

        // Panel tengah: kotak waktu dan status (GridLayout)
        JPanel panelTengah = new JPanel(new GridLayout(2, 1, 0, 8));
        panelTengah.setBackground(WARNA_KARTU);
        panelTengah.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(WARNA_EMAS, 2),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createEmptyBorder(6, 6, 6, 6),
                        BorderFactory.createLineBorder(WARNA_EMERALD, 1)
                )
        ));

        lblWaktu.setFont(new Font("Monospaced", Font.BOLD, 44));
        lblWaktu.setForeground(Color.WHITE);

        lblStatus.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblStatus.setForeground(WARNA_ABU);

        panelTengah.add(lblWaktu);
        panelTengah.add(lblStatus);

        // Panel bawah: tombol aksi (FlowLayout membungkus GridLayout)
        JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 6));
        panelBawah.setOpaque(false);

        JPanel panelTombol = new JPanel(new GridLayout(1, 4, 12, 0));
        panelTombol.setOpaque(false);

        aturGayaTombol(btnStart);
        aturGayaTombol(btnPause);
        aturGayaTombol(btnResume);
        aturGayaTombol(btnReset);

        panelTombol.add(btnStart);
        panelTombol.add(btnPause);
        panelTombol.add(btnResume);
        panelTombol.add(btnReset);
        panelBawah.add(panelTombol);

        // Event Listener: ActionListener langsung pada setiap tombol
        btnStart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopwatch.start();
                if (!timer.isRunning()) {
                    timer.start();
                }
                perbaruiTampilan();
            }
        });

        btnPause.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopwatch.pause();
                timer.stop();
                perbaruiTampilan();
            }
        });

        btnResume.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopwatch.resume();
                if (!timer.isRunning()) {
                    timer.start();
                }
                perbaruiTampilan();
            }
        });

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.stop();
                stopwatch.reset();
                perbaruiTampilan();
            }
        });

        add(panelHeader, BorderLayout.NORTH);
        add(panelTengah, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);

        perbaruiTampilan();
    }

    private void aturGayaTombol(JButton tombol) {
        tombol.setFont(new Font("SansSerif", Font.BOLD, 13));
        tombol.setFocusPainted(false);
        tombol.setOpaque(true);
        tombol.setPreferredSize(new Dimension(110, 38));
    }

    private void perbaruiWarnaTombol(JButton tombol, boolean utama) {
        if (!tombol.isEnabled()) {
            tombol.setBackground(WARNA_NONAKTIF);
            tombol.setForeground(WARNA_ABU);
            tombol.setBorder(BorderFactory.createLineBorder(new Color(50, 60, 56), 1));
        } else if (utama) {
            tombol.setBackground(WARNA_HIJAU);
            tombol.setForeground(Color.WHITE);
            tombol.setBorder(BorderFactory.createLineBorder(WARNA_EMERALD, 1));
        } else {
            tombol.setBackground(WARNA_TOMBOL_GELAP);
            tombol.setForeground(WARNA_EMAS);
            tombol.setBorder(BorderFactory.createLineBorder(WARNA_EMAS, 1));
        }
    }

    public void perbaruiTampilan() {
        lblWaktu.setText(stopwatch.getWaktuFormat());
        lblStatus.setText(stopwatch.getStatus());

        if (stopwatch.isBerjalan()) {
            lblStatus.setForeground(WARNA_EMERALD);
        } else if (stopwatch.isDijeda()) {
            lblStatus.setForeground(WARNA_EMAS);
        } else {
            lblStatus.setForeground(WARNA_ABU);
        }

        btnStart.setEnabled(!stopwatch.isBerjalan() && !stopwatch.isDijeda());
        btnPause.setEnabled(stopwatch.isBerjalan());
        btnResume.setEnabled(stopwatch.isDijeda());
        btnReset.setEnabled(stopwatch.isBerjalan() || stopwatch.isDijeda() || !stopwatch.isNol());

        perbaruiWarnaTombol(btnStart, true);
        perbaruiWarnaTombol(btnPause, false);
        perbaruiWarnaTombol(btnResume, true);
        perbaruiWarnaTombol(btnReset, false);
    }

    public void hentikanTimer() {
        timer.stop();
    }
}
