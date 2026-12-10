import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        // Menjalankan GUI stopwatch pada thread khusus Swing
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
