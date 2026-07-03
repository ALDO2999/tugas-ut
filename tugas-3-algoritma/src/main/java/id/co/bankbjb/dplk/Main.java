package id.co.bankbjb.dplk;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Array Gaji berdasarkan Golongan (index 0=A, 1=B, 2=C)
        int[] gaji = {5000000, 6500000, 9500000};

        int[] persenLembur = {30, 32, 34, 36, 38};

        Scanner sc = new Scanner(System.in);

        // inputan
        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        String golongan = sc.next().toUpperCase();

        // inputt jam lembur
        System.out.print("Masukkan Jumlah Jam Lembur (0 jika tidak lembur): ");
        int jamLembur = sc.nextInt();

        // pengkondisian gaji berdasarkan golongan
        int gajiPokok;
        if (golongan.equals("A")) {
            gajiPokok = gaji[0];
        } else if (golongan.equals("B")) {
            gajiPokok = gaji[1];
        } else if (golongan.equals("C")) {
            gajiPokok = gaji[2];
        } else {
            System.out.println("Golongan tidak valid!");
            return;
        }

        // menghitung lemburan
        double gajiLembur;
        int indexLembur;
        if (jamLembur == 0) {
            gajiLembur = 0;
            indexLembur = -1;
        } else if (jamLembur == 1) {
            indexLembur = 0;
            gajiLembur = (persenLembur[indexLembur] / 100.0) * gajiPokok;
        } else if (jamLembur == 2) {
            indexLembur = 1;
            gajiLembur = (persenLembur[indexLembur] / 100.0) * gajiPokok;
        } else if (jamLembur == 3) {
            indexLembur = 2;
            gajiLembur = (persenLembur[indexLembur] / 100.0) * gajiPokok;
        } else if (jamLembur == 4) {
            indexLembur = 3;
            gajiLembur = (persenLembur[indexLembur] / 100.0) * gajiPokok;
        } else { // >= 5 jam
            indexLembur = 4;
            gajiLembur = (persenLembur[indexLembur] / 100.0) * gajiPokok;
        }

        // Menghitung jumlah gaji
        double totalGaji = gajiPokok + gajiLembur;

        // output
        System.out.println("\n======= SLIP GAJI KARYAWAN =======");
        System.out.println("Golongan         : " + golongan);
        System.out.printf("Gaji Pokok       : Rp %,.0f%n", (double) gajiPokok);
        System.out.println("Jam Lembur       : " + jamLembur + " Jam");
        if (jamLembur > 0) {
            System.out.println("Persentase Lembur: " + persenLembur[indexLembur] + "%");
            System.out.printf("Gaji Lembur      : Rp %,.0f%n", gajiLembur);
        } else {
            System.out.println("Gaji Lembur      : Rp 0");
        }
        System.out.printf("Total Gaji       : Rp %,.0f%n", totalGaji);
        System.out.println("==================================");

        sc.close();
    }
}