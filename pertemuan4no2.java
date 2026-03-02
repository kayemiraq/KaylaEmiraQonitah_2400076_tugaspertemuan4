package com.mycompany.pertemuan4;

import java.util.Scanner;

public class pertemuan4no2 {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         System.out.println("Masukkan angka batas awal: ");
         int batasAwal = input.nextInt();
         
         System.out.println("Masukkan angka batas akhir: ");
         int batasAkhir = input.nextInt();
         
         System.out.println("Deret bilangan genap dari " + batasAwal + " hingga " + batasAkhir + ":");
         
         for (int i = batasAwal; i <= batasAkhir; i++) {
             if (i % 2 == 0) {
                 System.out.println(i + " ");
             }
         }
    }
}
