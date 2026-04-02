abstract class Tiket {

    // Encapsulation (private)
    private String kodeBooking;
    private String nama;
    private String tujuan;
    private String namaKereta;

    // Constructor
    public Tiket(String kodeBooking, String nama, String tujuan, String namaKereta) {
        this.kodeBooking = kodeBooking;
        this.nama = nama;
        this.tujuan = tujuan;
        this.namaKereta = namaKereta;
    }

    // Getter
    public String getKodeBooking() {
        return kodeBooking;
    }

    public String getNama() {
        return nama;
    }

    public String getTujuan() {
        return tujuan;
    }

    public String getNamaKereta() {
        return namaKereta;
    }

    // Abstract method (WAJIB diisi di turunan)
    public abstract double hitungHarga();

    public abstract String getJenisTiket();

    // Method tampil
    public void tampilkanInfo() {
        System.out.println("Jenis Tiket  : " + getJenisTiket());
        System.out.println("Kereta       : " + namaKereta);
        System.out.println("Kode Booking : " + kodeBooking);
        System.out.println("Nama         : " + nama);
        System.out.println("Tujuan       : " + tujuan);
        System.out.println("Harga        : " + hitungHarga());
        System.out.println("============================");
    }
}
