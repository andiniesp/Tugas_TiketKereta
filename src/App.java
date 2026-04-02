public class App {
    public static void main(String[] args) {

        System.out.println("====== TIKET KERETA API ======\n");

        Tiket t1 = new TiketEkonomi("KB01", "Ann", "Bandung", "Argo Parahyangan");
        Tiket t2 = new TiketBisnis("KB02", "Budi", "Jakarta", "Bima sakti");
        Tiket t3 = new TiketEksekutif("KB03", "Siti", "Surabaya", "Kereta Api Eksekutif");

        t1.tampilkanInfo();
        t2.tampilkanInfo();
        t3.tampilkanInfo();

        // Interface dipakai
        System.out.println("=== METODE PEMBAYARAN ===");
        TiketEksekutif tEksekutif = (TiketEksekutif) t3;
        tEksekutif.metodeBayar();
    }
}
