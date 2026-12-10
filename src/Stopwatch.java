// Class ini menyimpan hitungan waktu dan status stopwatch
public final class Stopwatch {

    private int jam;
    private int menit;
    private int detik;
    private int seperseratusDetik; // 0 sampai 99 (100 = 1 detik)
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
        seperseratusDetik = 0;
        berjalan = false;
        dijeda = false;
    }

    // Menambah waktu setiap kali timer berdetak (tiap 10 milidetik)
    public void tambahWaktu() {
        if (!berjalan) {
            return;
        }

        seperseratusDetik++;
        if (seperseratusDetik == 100) {
            seperseratusDetik = 0;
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

    // %02d membuat angka selalu 2 digit, contohnya 5 ditulis 05
    public String ambilTeksWaktu() {
        return String.format("%02d:%02d:%02d.%02d", jam, menit, detik, seperseratusDetik);
    }

    public String ambilStatus() {
        if (berjalan) {
            return "RUNNING";
        } else if (dijeda) {
            return "PAUSED";
        } else {
            return "READY";
        }
    }

    public boolean sedangBerjalan() {
        return berjalan;
    }

    public boolean sedangDijeda() {
        return dijeda;
    }

    public boolean waktuMasihNol() {
        return jam == 0 && menit == 0 && detik == 0 && seperseratusDetik == 0;
    }
}
