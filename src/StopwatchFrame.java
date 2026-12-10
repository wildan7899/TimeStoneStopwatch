import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;

// Top-level Container Class: JFrame sebagai jendela utama aplikasi
public final class StopwatchFrame extends JFrame {

    // Penanda versi class bawaan Java supaya tidak muncul peringatan kuning
    private static final long serialVersionUID = 1L;

    private final StopwatchPanel stopwatchPanel;

    public StopwatchFrame(Stopwatch stopwatch) {
        setTitle("Time Stone - Doctor Strange Stopwatch");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(580, 420);
        setMinimumSize(new Dimension(520, 380));
        setLocationRelativeTo(null); // Membuka jendela tepat di tengah layar

        stopwatchPanel = new StopwatchPanel(stopwatch);
        add(stopwatchPanel, BorderLayout.CENTER);

        // Menghentikan timer saat pengguna menutup jendela
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                stopwatchPanel.hentikanTimer();
            }
        });
    }

    public StopwatchPanel ambilPanelStopwatch() {
        return stopwatchPanel;
    }
}
