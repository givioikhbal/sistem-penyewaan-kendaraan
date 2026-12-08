package rental;

public class Mobil extends Kendaraan {

    private int jumlahPintu;
    private static final double BIAYA_ASURANSI = 50000;

    public Mobil(String plat, String merk, double tarifPerHari, int jumlahPintu) {
        super(plat, merk, tarifPerHari);
        this.jumlahPintu = jumlahPintu;
    }

    @Override
    public double hitungBiaya(int hari) {
        return super.hitungBiaya(hari) + BIAYA_ASURANSI;
    }

    @Override
    public String getJenis() {
        return "Mobil";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("         -> " + jumlahPintu + " pintu, plat " + plat + " (biaya asuransi Rp50.000)");
    }
}
