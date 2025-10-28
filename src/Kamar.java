

public class Kamar {
    private String namaKamar;
    private double hargaPerMalam;

    /**
     *
     * @param namaKamar
     * @param hargaPerMalam
     */
    public Kamar(String namaKamar, double hargaPerMalam) {
        this.setNamaKamar(namaKamar);
        this.setHargaPerMalam(hargaPerMalam);
    }

    public String getNamaKamar() {
        return namaKamar;
    }

    public void setNamaKamar(String namaKamar) {
        this.namaKamar = namaKamar;
    }

    public double getHargaPerMalam() {
        return hargaPerMalam;
    }

    public void setHargaPerMalam(double hargaPerMalam) {
        this.hargaPerMalam = hargaPerMalam;
    }

}



