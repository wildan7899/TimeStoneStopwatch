/**
 * Logika inti penghitungan waktu stopwatch menggunakan System.nanoTime()
 * agar durasi tetap akurat dan tidak terakumulasi kesalahan interval Timer.
 */
public class Stopwatch {

    private static final long NANOS_PER_MILLI = 1_000_000L;
    private static final long MILLIS_PER_MINUTE = 60_000L;

    private long startTimeNanos;
    private long accumulatedNanos;
    private boolean running;
    private boolean paused;

    public Stopwatch() {
        reset();
    }

    /** Memulai stopwatch dari nol jika belum berjalan dan tidak sedang dijeda. */
    public void start() {
        if (running || paused) {
            return;
        }
        accumulatedNanos = 0L;
        startTimeNanos = System.nanoTime();
        running = true;
        paused = false;
    }

    /** Menghentikan sementara stopwatch dan menyimpan durasi yang telah berjalan. */
    public void pause() {
        if (!running) {
            return;
        }
        accumulatedNanos += System.nanoTime() - startTimeNanos;
        running = false;
        paused = true;
    }

    /** Melanjutkan stopwatch dari durasi terakhir saat dijeda. */
    public void resume() {
        if (running || !paused) {
            return;
        }
        startTimeNanos = System.nanoTime();
        running = true;
        paused = false;
    }

    /** Mengembalikan stopwatch ke kondisi awal (00:00:00.00). */
    public final void reset() {
        startTimeNanos = 0L;
        accumulatedNanos = 0L;
        running = false;
        paused = false;
    }

    /** Mengembalikan total durasi yang telah berlalu dalam satuan nanodetik. */
    public long getElapsedNanos() {
        if (running) {
            return accumulatedNanos + (System.nanoTime() - startTimeNanos);
        }
        return accumulatedNanos;
    }

    /** Mengembalikan format waktu HH:mm:ss.SS. */
    public String getFormattedTime() {
        long totalMillis = getElapsedNanos() / NANOS_PER_MILLI;
        long centiseconds = (totalMillis / 10L) % 100L;
        long seconds = (totalMillis / 1000L) % 60L;
        long minutes = (totalMillis / 60_000L) % 60L;
        long hours = totalMillis / 3_600_000L;
        return String.format("%02d:%02d:%02d.%02d", hours, minutes, seconds, centiseconds);
    }

    /** Mengembalikan progres detik dalam rentang 0.0 hingga 1.0 untuk busur lingkaran. */
    public double getSecondProgress() {
        long totalMillis = getElapsedNanos() / NANOS_PER_MILLI;
        return (totalMillis % MILLIS_PER_MINUTE) / (double) MILLIS_PER_MINUTE;
    }

    public boolean isRunning() {
        return running;
    }

    public boolean isPaused() {
        return paused;
    }

    public String getStatusText() {
        if (running) {
            return "RUNNING";
        }
        if (paused) {
            return "PAUSED";
        }
        return "READY";
    }
}
