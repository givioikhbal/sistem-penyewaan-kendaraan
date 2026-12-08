package rental;

public class Motor extends Kendaraan {

    private int kapasitasMesin;

    public Motor(String plat, String merk, double tarifPerHari, int kapasitasMesin) {
        super(plat, merk, tarifPerHari);
        this.kapasitasMesin = kapasitasMesin;
    }

    @Override
    public String getJenis() {
        return "Motor";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("         -> mesin " + kapasitasMesin + " cc");
    }
}
