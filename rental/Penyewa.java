package rental;

public class Penyewa {

    private String nama;
    private String noHp;

    public Penyewa(String nama, String noHp) {
        this.nama = nama;
        this.noHp = noHp;
    }

    public Penyewa(String nama) {
        this(nama, "-");
    }

    public String getNama() { return nama; }
    public String getNoHp() { return noHp; }
}
