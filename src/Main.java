import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        // Mengatur gaya tampilan supaya warna tombol tampil sama di semua sistem operasi
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
            // Jika gagal, aplikasi tetap jalan dengan tampilan bawaan komputer
        }

        // Menjalankan tampilan GUI dengan aman di jalur khusus Java Swing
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
