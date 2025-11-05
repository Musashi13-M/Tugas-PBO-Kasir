/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kasirsederhana;

/**
 *
 * @author MUNYB
 */
import java.util.Scanner;
public class KasirSederhana {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);

String namaBarang;
int harga, jumlah, total, bayar;
double diskon = 0, totalBayar;

System.out.println("=== Program Kasir Sederhana ===");
System.out.print("Masukkan nama barang: ");
namaBarang = input.nextLine();

System.out.print("Masukkan harga barang: ");
harga = input.nextInt();

System.out.print("Masukkan jumlah barang: ");
jumlah = input.nextInt();

total = harga * jumlah;

if (total >= 100000) {
diskon = 0.10; // diskon 10%
} else if (total >= 50000) {
diskon = 0.05; // diskon 5%
}

totalBayar = total - (total * diskon);

System.out.println("\n=== Struk Pembayaran ===");
System.out.println("Nama Barang : " + namaBarang);
System.out.println("Harga Barang: Rp " + harga);
System.out.println("Jumlah      : " + jumlah);
System.out.println("Total       : Rp " + total);
System.out.println("Diskon      : " + (diskon * 100) + "%");
System.out.println("Total : Rp " + totalBayar);

System.out.println("===============================");
System.out.print("Masukkan uang pembayaran: ");
bayar = input.nextInt();
System.out.println("Kembalian   : Rp " + (bayar - totalBayar));
System.out.println("=== Terima Kasih Telah Berbelanja! ===");
}
}
