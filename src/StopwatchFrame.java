import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;

// Top-level Container Class: JFrame
public final class StopwatchFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private final StopwatchPanel stopwatchPanel;

    public StopwatchFrame(Stopwatch stopwatch) {
        setTitle("Time Stone - Doctor Strange Stopwatch");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(580, 420);
        setMinimumSize(new Dimension(520, 380));
        setLocationRelativeTo(null);

        stopwatchPanel = new StopwatchPanel(stopwatch);
        add(stopwatchPanel, BorderLayout.CENTER);

        // Hentikan timer saat jendela ditutup
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                stopwatchPanel.hentikanTimer();
            }
        });
    }

    public StopwatchPanel getStopwatchPanel() {
        return stopwatchPanel;
    }
}
