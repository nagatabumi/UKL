/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklno6;
import java.util.Scanner;
/**
 *
 * @author LENOVO
 */
public class UKLno6 {

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan    : ");
        String nama = input.nextLine();

        System.out.print("Masukkan golongan (A/B/C)  : ");
        char golongan = input.next().toUpperCase().charAt(0);

        System.out.print("Masukkan pemakaian (kWh)   : ");
        int kWh = input.nextInt();

        int tarif = 0;
        if (golongan == 'A') {
            tarif = 1200;
        } else if (golongan == 'B') {
            tarif = 1500;
        } else if (golongan == 'C') {
            tarif = 1800;
        } else {
            System.out.println("Golongan tidak valid!");
            return;
        }

        // Hitung total tagihan awal
        double totalAwal = kWh * tarif;
        double totalAkhir = totalAwal;

        
        if (kWh > 500) {
            totalAkhir += totalAwal * 0.10;
        }

        System.out.println("\n===== RINCIAN TAGIHAN LISTRIK =====");
        System.out.println("Nama Pelanggan          : " + nama);
        System.out.println("Golongan Listrik        : " + golongan);
        System.out.println("Pemakaian Listrik (kWh) : " + kWh);
        System.out.println("---------------------------------------");
        System.out.println("Total sebelum tambahan  : Rp " + totalAwal);
        System.out.println("Total tagihan akhir     : Rp " + totalAkhir);
        System.out.println("=======================================");
    }
}
