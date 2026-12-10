import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/**
 * Intermediate Container (JPanel) utama untuk Time Stone Stopwatch.
 * Menggabungkan BorderLayout, GridLayout, FlowLayout, Graphics2D untuk ornamen
 * lingkaran mistis, serta ActionListener dengan override actionPerformed().
 */
public class StopwatchPanel extends JPanel implements ActionListener {

    private static final int TIMER_DELAY_MS = 30;
    private static final String CMD_TICK = "TICK";
    private static final String CMD_START = "START";
    private static final String CMD_PAUSE = "PAUSE";
    private static final String CMD_RESUME = "RESUME";
    private static final String CMD_RESET = "RESET";

    // Palet warna Doctor Strange: obsidian, hijau emerald, dan aksen emas.
    private static final Color BG_OBSIDIAN = new Color(9, 13, 11);
    private static final Color BG_BUTTON = new Color(18, 34, 27);
    private static final Color BG_BUTTON_HOVER = new Color(25, 58, 43);
    private static final Color BG_PRIMARY = new Color(16, 133, 88);
    private static final Color BG_PRIMARY_HOVER = new Color(22, 163, 108);
    private static final Color BG_DISABLED = new Color(22, 28, 25);

    private static final Color EMERALD_GLOW = new Color(52, 211, 153);
    private static final Color EMERALD_SOFT = new Color(16, 185, 129, 75);
    private static final Color GOLD_ACCENT = new Color(212, 175, 55);
    private static final Color GOLD_SOFT = new Color(212, 175, 55, 80);
    private static final Color TEXT_MUTED = new Color(148, 163, 158);
    private static final Color TEXT_DISABLED = new Color(82, 96, 90);

    private final Stopwatch stopwatch;
    private final Timer uiTimer;

    private final JLabel lblTime = new JLabel("00:00:00.00", SwingConstants.CENTER);
    private final JLabel lblStatus = new JLabel("READY", SwingConstants.CENTER);

    private final JButton btnStart;
    private final JButton btnPause;
    private final JButton btnResume;
    private final JButton btnReset;
    private final MysticDialPanel dialPanel;

    public StopwatchPanel(Stopwatch stopwatch) {
        this.stopwatch = stopwatch;
        this.uiTimer = new Timer(TIMER_DELAY_MS, this);
        this.uiTimer.setActionCommand(CMD_TICK);

        // Layout Class 1: BorderLayout sebagai kerangka utama panel.
        setLayout(new BorderLayout(0, 8));
        setBackground(BG_OBSIDIAN);
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        btnStart = createControlButton("Start", CMD_START, true);
        btnPause = createControlButton("Pause", CMD_PAUSE, false);
        btnResume = createControlButton("Resume", CMD_RESUME, true);
        btnReset = createControlButton("Reset", CMD_RESET, false);

        dialPanel = new MysticDialPanel();

        add(buildHeaderPanel(), BorderLayout.NORTH);
        add(dialPanel, BorderLayout.CENTER);
        add(buildControlPanel(), BorderLayout.SOUTH);

        refreshView();
    }

    private JPanel buildHeaderPanel() {
        // Layout Class 2: GridLayout (2 baris x 1 kolom) untuk judul dan subjudul.
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 4));
        header.setOpaque(false);

        JLabel lblTitle = new JLabel("TIME STONE", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Serif", Font.BOLD, 24));
        lblTitle.setForeground(GOLD_ACCENT);

        JLabel lblSubtitle = new JLabel("EYE OF AGAMOTTO CHRONOMETER", SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblSubtitle.setForeground(TEXT_MUTED);

        header.add(lblTitle);
        header.add(lblSubtitle);
        return header;
    }

    private JPanel buildControlPanel() {
        // Layout Class 3: FlowLayout membungkus GridLayout 4 tombol agar terpusat rapi.
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
        wrapper.setOpaque(false);

        JPanel buttonGrid = new JPanel(new GridLayout(1, 4, 12, 0));
        buttonGrid.setOpaque(false);
        buttonGrid.add(btnStart);
        buttonGrid.add(btnPause);
        buttonGrid.add(btnResume);
        buttonGrid.add(btnReset);

        wrapper.add(buttonGrid);
        return wrapper;
    }

    private JButton createControlButton(String text, String command, boolean primary) {
        JButton button = new JButton(text);
        button.setActionCommand(command);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(112, 38));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(this);
        button.addMouseListener(new ButtonHoverHandler(button, primary));
        styleButton(button, primary, false);
        return button;
    }

    private void styleButton(JButton button, boolean primary, boolean hovered) {
        if (!button.isEnabled()) {
            button.setBackground(BG_DISABLED);
            button.setForeground(TEXT_DISABLED);
            button.setBorder(BorderFactory.createLineBorder(new Color(40, 50, 46), 1));
            return;
        }

        if (primary) {
            button.setBackground(hovered ? BG_PRIMARY_HOVER : BG_PRIMARY);
            button.setForeground(Color.WHITE);
            button.setBorder(BorderFactory.createLineBorder(EMERALD_GLOW, 1));
        } else {
            button.setBackground(hovered ? BG_BUTTON_HOVER : BG_BUTTON);
            button.setForeground(GOLD_ACCENT);
            button.setBorder(BorderFactory.createLineBorder(GOLD_ACCENT, 1));
        }
    }

    /** Event Method Override eksplisit dari interface ActionListener. */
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

    private void updateTimeDisplay() {
        lblTime.setText(stopwatch.getFormattedTime());
        dialPanel.repaint();
    }

    /** Menyinkronkan angka waktu, indikator status, dan state tombol. */
    public void refreshView() {
        lblTime.setText(stopwatch.getFormattedTime());
        lblStatus.setText(stopwatch.getStatusText());

        if (stopwatch.isRunning()) {
            lblStatus.setForeground(EMERALD_GLOW);
        } else if (stopwatch.isPaused()) {
            lblStatus.setForeground(GOLD_ACCENT);
        } else {
            lblStatus.setForeground(TEXT_MUTED);
        }

        boolean running = stopwatch.isRunning();
        boolean paused = stopwatch.isPaused();
        boolean hasElapsed = stopwatch.getElapsedNanos() > 0L;

        btnStart.setEnabled(!running && !paused);
        btnPause.setEnabled(running);
        btnResume.setEnabled(paused);
        btnReset.setEnabled(running || paused || hasElapsed);

        styleButton(btnStart, true, false);
        styleButton(btnPause, false, false);
        styleButton(btnResume, true, false);
        styleButton(btnReset, false, false);

        dialPanel.repaint();
    }

    /** Menghentikan timer dengan aman saat jendela ditutup. */
    public void stopTimer() {
        uiTimer.stop();
    }

    /**
     * Panel tengah yang menggambar ornamen lingkaran mistis Time Stone
     * menggunakan Graphics2D di belakang angka stopwatch.
     */
    private class MysticDialPanel extends JPanel {

        private MysticDialPanel() {
            setLayout(new GridLayout(1, 1));
            setOpaque(false);

            JPanel centerText = new JPanel(new GridLayout(2, 1, 0, 6));
            centerText.setOpaque(false);
            centerText.setBorder(BorderFactory.createEmptyBorder(115, 20, 115, 20));

            lblTime.setFont(new Font("Monospaced", Font.BOLD, 38));
            lblTime.setForeground(Color.WHITE);

            lblStatus.setFont(new Font("SansSerif", Font.BOLD, 12));
            lblStatus.setForeground(TEXT_MUTED);

            centerText.add(lblTime);
            centerText.add(lblStatus);
            add(centerText);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int size = Math.min(getWidth(), getHeight()) - 28;
            if (size < 160) {
                g2.dispose();
                return;
            }

            int cx = getWidth() / 2;
            int cy = getHeight() / 2;
            int radius = size / 2;

            // Lingkaran dasar gelap dan aksen emas luar (Eye of Agamotto).
            g2.setColor(new Color(12, 24, 19));
            g2.fillOval(cx - radius, cy - radius, size, size);

            g2.setStroke(new BasicStroke(2.2f));
            g2.setColor(GOLD_ACCENT);
            g2.drawOval(cx - radius, cy - radius, size, size);

            // Ornamen geometris mistis (2 persegi berotasi 45 derajat) di dalam cincin.
            int innerSquareRadius = (int) (radius * 0.90);
            g2.setStroke(new BasicStroke(1.0f));
            g2.setColor(GOLD_SOFT);
            drawRotatedSquare(g2, cx, cy, innerSquareRadius, 0);
            drawRotatedSquare(g2, cx, cy, innerSquareRadius, Math.PI / 4.0);

            // Cincin emerald bagian dalam.
            int emeraldRadius = (int) (radius * 0.80);
            g2.setStroke(new BasicStroke(2.0f));
            g2.setColor(EMERALD_SOFT);
            g2.drawOval(cx - emeraldRadius, cy - emeraldRadius, emeraldRadius * 2, emeraldRadius * 2);

            // 12 tanda radial kronometer.
            g2.setStroke(new BasicStroke(1.5f));
            g2.setColor(GOLD_ACCENT);
            for (int i = 0; i < 12; i++) {
                double angle = Math.toRadians(i * 30.0);
                int x1 = cx + (int) (Math.cos(angle) * (radius - 4));
                int y1 = cy + (int) (Math.sin(angle) * (radius - 4));
                int x2 = cx + (int) (Math.cos(angle) * (radius - 13));
                int y2 = cy + (int) (Math.sin(angle) * (radius - 13));
                g2.drawLine(x1, y1, x2, y2);
            }

            // Busur progres emerald mengikuti detik berjalan (0-60 detik).
            int sweepAngle = (int) Math.round(-stopwatch.getSecondProgress() * 360.0);
            if (sweepAngle != 0) {
                g2.setStroke(new BasicStroke(3.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.setColor(EMERALD_GLOW);
                g2.drawArc(cx - emeraldRadius, cy - emeraldRadius,
                        emeraldRadius * 2, emeraldRadius * 2, 90, sweepAngle);
            }

            g2.dispose();
        }

        private void drawRotatedSquare(Graphics2D g2, int cx, int cy, int r, double angleOffset) {
            int[] xs = new int[4];
            int[] ys = new int[4];
            for (int i = 0; i < 4; i++) {
                double angle = angleOffset + (i * Math.PI / 2.0);
                xs[i] = cx + (int) Math.round(Math.cos(angle) * r);
                ys[i] = cy + (int) Math.round(Math.sin(angle) * r);
            }
            g2.drawPolygon(xs, ys, 4);
        }
    }

    /** Efek hover sederhana pada tombol kontrol. */
    private class ButtonHoverHandler extends MouseAdapter {
        private final JButton button;
        private final boolean primary;

        private ButtonHoverHandler(JButton button, boolean primary) {
            this.button = button;
            this.primary = primary;
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            if (button.isEnabled()) {
                styleButton(button, primary, true);
            }
        }

        @Override
        public void mouseExited(MouseEvent e) {
            styleButton(button, primary, false);
        }
    }
}
