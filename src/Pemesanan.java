

public class Pemesanan {
    public static final double DISCOUNT = 0.1;
    private String namaTamu;
    private Kamar kamar;
    private int jumlahMalam;


    /**
     *
     * @param namaTamu
     * @param kamar
     * @param jumlahMalam
     */
    public Pemesanan(String namaTamu, Kamar kamar, int jumlahMalam) {
        this.namaTamu = namaTamu;
        this.kamar = kamar;
        this.jumlahMalam = jumlahMalam;
    }



    //Extrack Method hitungTotal awalnya di kelas main
    //dipindahkan ke class pemesanan

    public double hitungTotal() {
        double total = kamar.getHargaPerMalam() * jumlahMalam;
        if (jumlahMalam > 5) {
            total -= total * DISCOUNT; // diskon 10%
        }
        return total;
    }


    public void tampilkanStruk() {
        System.out.println("\n=== STRUK PEMESANAN ===");
        System.out.println("Nama Tamu   : " + namaTamu);
        System.out.println("Tipe Kamar  : " + kamar.getNamaKamar());
        System.out.println("Lama Inap   : " + jumlahMalam + " malam");
        System.out.println("Total Bayar : Rp" + hitungTotal());
        System.out.println("========================");
    }
}
