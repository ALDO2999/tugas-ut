package id.co.bankbjb.dplk;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String golongan;
        int jamLembur;
        double gajiPokok = 0;
        double persenLembur = 0;
        double gajiLembur;
        double totalGaji;

        // inputan
        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        golongan = input.nextLine();

        System.out.print("Masukkan Jam Lembur: ");
        jamLembur = input.nextInt();

        // hitunggaji pokok berdasarkan golongan
        if (golongan.equalsIgnoreCase("A")) {
            gajiPokok = 5000000;
        } else if (golongan.equalsIgnoreCase("B")) {
            gajiPokok = 6500000;
        } else if (golongan.equalsIgnoreCase("C")) {
            gajiPokok = 9500000;
        } else {
            System.out.println("Golongan tidak valid!");
            return;
        }

        // perhitungan lembur dalam persen
        if (jamLembur == 1) {
            persenLembur = 0.30;
        } else if (jamLembur == 2) {
            persenLembur = 0.32;
        } else if (jamLembur == 3) {
            persenLembur = 0.34;
        } else if (jamLembur == 4) {
            persenLembur = 0.36;
        } else if (jamLembur >= 5) {
            persenLembur = 0.38;
        } else {
            persenLembur = 0;
        }

        // kalkulasi gaji +lembur
        gajiLembur = gajiPokok * persenLembur;

        // Menghitung total penghasilan
        totalGaji = gajiPokok + gajiLembur;

        // format indo
        NumberFormat rupiah = NumberFormat.getInstance(new Locale("id", "ID"));

        System.out.println("\n===== HASIL PERHITUNGAN =====");
        System.out.println("Golongan Karyawan : " + golongan.toUpperCase());
        System.out.println("Gaji Pokok        : Rp " + rupiah.format(gajiPokok));
        System.out.println("Gaji Lembur       : Rp " + rupiah.format(gajiLembur));
        System.out.println("Total Penghasilan : Rp " + rupiah.format(totalGaji));

        input.close();
    }
}