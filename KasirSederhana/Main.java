import java.util.Scanner;

public class Main {
    public static void Main(String[] args) {
        Scanner input = new
Scanner(System.in);

        String namaBarang;
        int harga, jumlah, total, bayar;
        double diskon = 0, totalBayar;

        System.out.println("=== Program Kasir Sederhana ===");
        System.out.print("Masukkan nama barang:");
        namaBarang = input.nextLine();

        System.out.print("Masukkan harga barang:");
        harga = input.nextInt();

        System.out.print("Masukkan jumlah barang:");
        jumlah = input.nextInt();

        total = harga*jumlah;

        if (total >= 10000) {
            diskon = 0.10;
        }
        else if (total >= 50000) {
        }

        totalBayar = total - (total*diskon);

        System.out.println("\n=== Struk Pembayaran ===");
        System.out.println("Nama Barang: " + namaBarang);
        System.out.println("Harga Barang: Rp" + harga);

        System.out.println("Jumlah:" + jumlah);
        System.out.println("Total: Rp" + total);

        System.out.println("Diskon      : " + (diskon * 100) + "%");
        System.out.println("Total       : Rp " + totalBayar);

        System.out.println("===============================");
    }
}