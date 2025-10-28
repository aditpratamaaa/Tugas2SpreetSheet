

public class Hotel {

    /**
     *
     * @param tipeKamar
     * @return
     */
    public Kamar pilihKamar(int tipeKamar) {
        switch (tipeKamar) {
            case 1:
                return new Kamar("Standar", 300000);
            case 2:
                return new Kamar("Deluxe", 500000);
            case 3:
                return new Kamar("Suite", 800000);
            default:
                return null;
        }
    }
}
