package Task2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        // Hitung dan tampilkan hasil operasi matematika
        // TODO: Implementasikan operasi berikut:
        // - Penjumlahan
        double penjumlahan = angka1 + angka2;
        // - Pengurangan
        double pengurangan = angka1 - angka2;
        // - Perkalian
        double perkalian = angka1 * angka2;
        // - Pembagian (perhatikan pembagian dengan nol)
        double pembagian = angka1 / angka2;
        int bagi = (int)angka1 / (int)angka2;
        // - Modulus/sisa bagi
        double modulus = angka1 % angka2;


        // Tampilkan hasil dengan format yang rapi
        System.out.println("\\n=== HASIL PERHITUNGAN ===");
        // Implementasi di sini...
        System.out.println( "Hasil " + angka1 + " + " + angka2 + " = " + penjumlahan);
        System.out.println( "Hasil " + angka1 + " - " + angka2 + " = " + pengurangan);
        System.out.println( "Hasil " + angka1 + " * " + angka2 + " = " + perkalian);
        System.out.println( "Hasil " + angka1 + " / " + angka2 + " = " + pembagian); // double
        System.out.println( "Hasil " + angka1 + " / " + angka2 + " = " + bagi); // int
        System.out.println( "Hasil " + angka1 + " % " + angka2 + " = " + modulus);


        scanner.close();
    }
}

