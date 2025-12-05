/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklno4;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author LENOVO
 */
public class UKLno4 {

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
        Random rand = new Random();
        ArrayList<Integer> tebakan = new ArrayList<>();

        int angkaBenar = rand.nextInt(100) + 1; 
        int guess = 0;

        System.out.println("===== GAME TEBAK ANGKA =====");
        System.out.println("Saya sudah memilih angka antara 1-100");
        System.out.println("Silahkan tebak!");

        while (guess != angkaBenar) {
            System.out.print("Masukkan tebakan Anda: ");
            guess = input.nextInt();
            tebakan.add(guess); 

            if (guess > angkaBenar) {
                System.out.println("Tebakan terlalu tinggi!\n");
            } else if (guess < angkaBenar) {
                System.out.println("Tebakan terlalu rendah!\n");
            } else {
                System.out.println("\n🎉 Anda menebak dengan benar!");
            }
        }

        
        System.out.println("\n===== RIWAYAT TEBAKAN ANDA =====");
        for (int i = 0; i < tebakan.size(); i++) {
            System.out.println("Tebakan ke-" + (i+1) + ": " + tebakan.get(i));
        }

        System.out.println("\nGame selesai, terima kasih sudah bermain!");
    }
}

