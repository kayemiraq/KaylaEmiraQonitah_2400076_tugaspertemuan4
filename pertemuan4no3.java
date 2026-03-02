package com.mycompany.pertemuan4;

import java.util.Scanner;

public class pertemuan4no3 {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         System.out.println("Masukkan angka pertama (a): ");
         int a = input.nextInt();
         
         System.out.println("Masukkan angka kedua (b): ");
         int b = input.nextInt();
         
         int nilaiA = a;
         int nilaiB = b;
         
         while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
         
        System.out.println("Hasil Pembagi Bersama Terbesar dari " + nilaiA + " dan " + nilaiB + " adalah: " + a);
    }
}
