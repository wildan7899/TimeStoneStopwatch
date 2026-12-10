import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Entry point aplikasi Time Stone — Doctor Strange Stopwatch.
 */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
            // Gunakan Look & Feel default OS jika CrossPlatform tidak tersedia.
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Stopwatch stopwatch = new Stopwatch();
                StopwatchFrame frame = new StopwatchFrame(stopwatch);
                frame.setVisible(true);
            }
        });
    }
}
