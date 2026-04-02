class TiketEksekutif extends Tiket implements Pembayaran {

    public TiketEksekutif(String kodeBooking, String nama, String tujuan, String namaKereta) {
        super(kodeBooking, nama, tujuan, namaKereta);
    }

    @Override
    public double hitungHarga() {
        return 300000;
    }

    @Override
    public String getJenisTiket() {
        return "Eksekutif";
    }

    @Override
    public void metodeBayar() {
        System.out.println("Metode Bayar : Transfer Bank");
    }
}
