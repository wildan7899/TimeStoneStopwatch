// Logika stopwatch memakai System.nanoTime() agar waktu tetap akurat
public final class Stopwatch {

    private static final long NANOS_PER_MILLI = 1_000_000L;
    private static final long MILLIS_PER_MINUTE = 60_000L;

    private long startTimeNanos;
    private long accumulatedNanos;
    private boolean running;
    private boolean paused;

    public Stopwatch() {
        reset();
    }

    public void start() {
        if (running || paused) {
            return;
        }
        accumulatedNanos = 0L;
        startTimeNanos = System.nanoTime();
        running = true;
        paused = false;
    }

    public void pause() {
        if (!running) {
            return;
        }
        accumulatedNanos += System.nanoTime() - startTimeNanos;
        running = false;
        paused = true;
    }

    public void resume() {
        if (running || !paused) {
            return;
        }
        startTimeNanos = System.nanoTime();
        running = true;
        paused = false;
    }

    public void reset() {
        startTimeNanos = 0L;
        accumulatedNanos = 0L;
        running = false;
        paused = false;
    }

    public long getElapsedNanos() {
        if (running) {
            return accumulatedNanos + (System.nanoTime() - startTimeNanos);
        }
        return accumulatedNanos;
    }

    // Format tampilan waktu HH:mm:ss.SS
    public String getFormattedTime() {
        long totalMillis = getElapsedNanos() / NANOS_PER_MILLI;
        long centiseconds = (totalMillis / 10L) % 100L;
        long seconds = (totalMillis / 1000L) % 60L;
        long minutes = (totalMillis / 60_000L) % 60L;
        long hours = totalMillis / 3_600_000L;
        return String.format("%02d:%02d:%02d.%02d", hours, minutes, seconds, centiseconds);
    }

    // Progres detik 0.0 - 1.0 untuk panjang busur lingkaran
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
