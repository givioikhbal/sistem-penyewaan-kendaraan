package rental;

public class Kendaraan {

    private static int jumlahKendaraan;
    public static String namaRental;

    static {
        namaRental = "Rental Maju Jaya";
        jumlahKendaraan = 0;
    }

    public static int getJumlahKendaraan() {
        return jumlahKendaraan;
    }

    protected String plat;
    protected String merk;

    private double tarifPerHari;
    private boolean tersedia;
    private Penyewa penyewa;

    public Kendaraan(String plat, String merk, double tarifPerHari) {
        this.plat = plat;
        this.merk = merk;
        this.tarifPerHari = tarifPerHari;
        this.tersedia = true;
        jumlahKendaraan++;
    }

    public String getPlat()       { return plat; }
    public boolean isTersedia()   { return tersedia; }
    public double getTarifPerHari() { return tarifPerHari; }

    public double hitungBiaya(int hari) {
        return tarifPerHari * hari;
    }

    public double hitungBiaya(int hari, double diskonPersen) {
        double total = hitungBiaya(hari);
        return total - (total * diskonPersen / 100);
    }

    public void sewa(Penyewa penyewa, int hari) {
        this.penyewa = penyewa;
        this.tersedia = false;
    }

    public void kembalikan() {
        this.penyewa = null;
        this.tersedia = true;
    }

    public String getJenis() {
        return "Kendaraan";
    }

    public void tampilkanInfo() {
        String status;
        if (tersedia) {
            status = "Tersedia";
        } else {
            status = "Disewa oleh " + penyewa.getNama();
        }
        System.out.printf("%-6s | %-10s | %-8s | Rp%,10.0f/hari | %s%n",
                getJenis(), merk, plat, tarifPerHari, status);
    }
}
