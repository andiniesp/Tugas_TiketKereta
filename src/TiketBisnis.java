class TiketBisnis extends Tiket {

    // Constructor
    public TiketBisnis(String kodeBooking, String nama, String tujuan, String namaKereta) {
        super(kodeBooking, nama, tujuan, namaKereta);
    }

    // Override method dari abstract class
    @Override
    public double hitungHarga() {
        return 200000;
    }

    @Override
    public String getJenisTiket() {
        return "Bisnis";
    }
}
