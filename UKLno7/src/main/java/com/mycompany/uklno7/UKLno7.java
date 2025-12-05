/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklno7;
import java.util.Scanner;
/**
 *
 * @author LENOVO
 */
public class UKLno7 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah paket photobooth: ");
        int n = input.nextInt();
        input.nextLine(); // buang newline

        String[] nama = new String[n];
        long[] biayaProduksi = new long[n];
        long[] hargaJual = new long[n];
        int[] eventTerjual = new int[n];

        long[] totalBiaya = new long[n];
        long[] totalPendapatan = new long[n];
        long[] labaRugi = new long[n];

        long totalKeseluruhan = 0;
        long labaTertinggi = Long.MIN_VALUE;
        String paketTertinggi = "";

        System.out.println("\n=== INPUT DATA PAKET PHOTOBOOTH ===");
        for (int i = 0; i < n; i++) {
            System.out.println("\nPaket ke-" + (i+1));
            System.out.print("Nama paket                     : ");
            nama[i] = input.nextLine();
            System.out.print("Biaya produksi per event (Rp)  : ");
            biayaProduksi[i] = input.nextLong();
            System.out.print("Harga jual per event (Rp)      : ");
            hargaJual[i] = input.nextLong();
            System.out.print("Jumlah event terjual           : ");
            eventTerjual[i] = input.nextInt();
            input.nextLine();

            totalBiaya[i] = biayaProduksi[i] * eventTerjual[i];
            totalPendapatan[i] = hargaJual[i] * eventTerjual[i];
            labaRugi[i] = totalPendapatan[i] - totalBiaya[i];

            totalKeseluruhan += labaRugi[i];

            if (labaRugi[i] > labaTertinggi) {
                labaTertinggi = labaRugi[i];
                paketTertinggi = nama[i];
            }
        }

        
        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println("Nama Paket\t| Total Biaya | Total Pendapatan | Laba/Rugi | Status");
        System.out.println("--------------------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            String status;
            if (labaRugi[i] > 0) status = "Laba";
            else if (labaRugi[i] < 0) status = "Rugi";
            else status = "Impas";

            System.out.printf("%-12s | Rp%-12d | Rp%-14d | Rp%-10d | %s\n",
                    nama[i], totalBiaya[i], totalPendapatan[i], labaRugi[i], status);
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total Laba/Rugi Keseluruhan : Rp" + totalKeseluruhan);
        System.out.println("Paket dengan Laba Tertinggi : " + paketTertinggi + " (Rp" + labaTertinggi + ")");
    }
}
