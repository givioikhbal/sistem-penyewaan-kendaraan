package rental;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Kendaraan> daftar = new ArrayList<>();
        daftar.add(new Mobil("B 1234 AB", "Avanza", 350000, 4));
        daftar.add(new Mobil("B 5678 CD", "Brio", 300000, 4));
        daftar.add(new Motor("B 1111 XY", "Vario", 100000, 125));
        daftar.add(new Motor("B 2222 ZZ", "NMAX", 150000, 155));

        System.out.println("=== SELAMAT DATANG DI " + Kendaraan.namaRental.toUpperCase() + " ===");

        boolean jalan = true;

        while (jalan) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Lihat daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Kembalikan kendaraan");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tampilkanDaftar(daftar);
                    break;
                case 2:
                    prosesSewa(daftar, input);
                    break;
                case 3:
                    prosesKembali(daftar, input);
                    break;
                case 0:
                    jalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }

        System.out.println("Terima kasih. Sampai jumpa!");
        input.close();
    }

    static void tampilkanDaftar(ArrayList<Kendaraan> daftar) {
        System.out.println("\nTotal kendaraan: " + Kendaraan.getJumlahKendaraan());
        int nomor = 1;
        for (Kendaraan k : daftar) {
            System.out.print(nomor + ". ");
            k.tampilkanInfo();
            nomor++;
        }
    }

    static void prosesSewa(ArrayList<Kendaraan> daftar, Scanner input) {
        tampilkanDaftar(daftar);
        System.out.print("Pilih nomor kendaraan: ");
        int no = input.nextInt();
        input.nextLine();

        if (no < 1 || no > daftar.size()) {
            System.out.println("Nomor tidak ada!");
            return;
        }
        Kendaraan k = daftar.get(no - 1);
        if (!k.isTersedia()) {
            System.out.println("Maaf, kendaraan sedang disewa.");
            return;
        }

        System.out.print("Nama penyewa : ");
        String nama = input.nextLine();
        System.out.print("Lama sewa (hari): ");
        int hari = input.nextInt();
        input.nextLine();

        if (hari <= 0) {
            System.out.println("Lama sewa harus lebih dari 0!");
            return;
        }

        double total;
        if (hari >= 3) {
            total = k.hitungBiaya(hari, 10);
            System.out.println("Selamat! Diskon 10% untuk sewa 3 hari atau lebih.");
        } else {
            total = k.hitungBiaya(hari);
        }
        System.out.printf("Total biaya: Rp%,.0f%n", total);

        System.out.print("Lanjutkan? (y/t): ");
        char jawab = input.nextLine().charAt(0);
        if (jawab == 'y' || jawab == 'Y') {
            Penyewa p = new Penyewa(nama);
            k.sewa(p, hari);
            System.out.println("Sewa berhasil dicatat.");
        } else {
            System.out.println("Sewa dibatalkan.");
        }
    }

    static void prosesKembali(ArrayList<Kendaraan> daftar, Scanner input) {
        System.out.print("Masukkan plat kendaraan: ");
        String plat = input.nextLine();

        boolean ketemu = false;
        for (Kendaraan k : daftar) {
            if (!k.getPlat().equalsIgnoreCase(plat)) {
                continue;
            }
            ketemu = true;
            if (k.isTersedia()) {
                System.out.println("Kendaraan ini tidak sedang disewa.");
            } else {
                k.kembalikan();
                System.out.println("Kendaraan " + k.getPlat() + " berhasil dikembalikan.");
            }
            break;
        }
        if (!ketemu) {
            System.out.println("Plat tidak ditemukan.");
        }
    }
}
