class TiketEkonomi extends Tiket {

    public TiketEkonomi(String kodeBooking, String nama, String tujuan, String namaKereta) {
        super(kodeBooking, nama, tujuan, namaKereta);
    }

    @Override
    public double hitungHarga() {
        return 100000;
    }

    @Override
    public String getJenisTiket() {
        return "Ekonomi";
    }
}
