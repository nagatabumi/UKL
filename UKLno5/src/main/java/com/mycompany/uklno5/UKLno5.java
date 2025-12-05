/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklno5;
import java.util.Arrays;
/**
 *
 * @author LENOVO
 */
public class UKLno5 {

    public static void main(String[] args) {
        int[] array = {1, 2, 2, 3, 3, 3, 4};

        Arrays.sort(array);

        int count = 1;
        for (int i = 0; i < array.length; i++) {
            if (i < array.length - 1 && array[i] == array[i + 1]) {
                count++;
            } else {
                System.out.println(array[i] + " muncul " + count + " kali");
                count = 1;
            }
        }
    }
}
