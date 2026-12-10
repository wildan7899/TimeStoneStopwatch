// Menyimpan data waktu dan status stopwatch
public final class Stopwatch {

    private int jam;
    private int menit;
    private int detik;
    private int centidetik;
    private boolean berjalan;
    private boolean dijeda;

    public Stopwatch() {
        reset();
    }

    public void start() {
        if (!berjalan && !dijeda) {
            reset();
            berjalan = true;
        }
    }

    public void pause() {
        if (berjalan) {
            berjalan = false;
            dijeda = true;
        }
    }

    public void resume() {
        if (!berjalan && dijeda) {
            berjalan = true;
            dijeda = false;
        }
    }

    public void reset() {
        jam = 0;
        menit = 0;
        detik = 0;
        centidetik = 0;
        berjalan = false;
        dijeda = false;
    }

    // Dipanggil setiap 10 ms (1 centidetik) oleh Timer
    public void tambahWaktu() {
        if (!berjalan) {
            return;
        }

        centidetik++;
        if (centidetik == 100) {
            centidetik = 0;
            detik++;
        }
        if (detik == 60) {
            detik = 0;
            menit++;
        }
        if (menit == 60) {
            menit = 0;
            jam++;
        }
    }

    public String getWaktuFormat() {
        return String.format("%02d:%02d:%02d.%02d", jam, menit, detik, centidetik);
    }

    public String getStatus() {
        if (berjalan) {
            return "RUNNING";
        } else if (dijeda) {
            return "PAUSED";
        } else {
            return "READY";
        }
    }

    public boolean isBerjalan() {
        return berjalan;
    }

    public boolean isDijeda() {
        return dijeda;
    }

    public boolean isNol() {
        return jam == 0 && menit == 0 && detik == 0 && centidetik == 0;
    }
}
