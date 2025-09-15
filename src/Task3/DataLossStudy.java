package Task3;

public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("\\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow!

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:
        // - Konversi mata uang (rupiah ke dollar dengan presisi)
        System.out.println("3. Konversi mata uang(rupiah ke dollar)");
        double Rupiah = 1730250;
        double kursDollar = 16403.39;
        int konversiInt = (int)Rupiah / (int)kursDollar;

        System.out.println("Nilai Rupiah: Rp." + Rupiah);
        System.out.println("Nilai setelah konversi ke Dollar: $" + konversiInt);
        System.out.println("Data yang hilang: " + (Rupiah / kursDollar - konversiInt));
        // - Pengukuran jarak GPS
        System.out.println("4. Pengukuran jarak GPS:");
        double JarakGps = 157.65;
        int jarakUkur = (int) JarakGps;

        System.out.println("Jarak GPS: " + JarakGps + "Km");
        System.out.println("Nilai setelah casting ke int: " + jarakUkur);
        System.out.println("Data yang hilang: " + (JarakGps - jarakUkur));
        // - Perhitungan waktu dengan milidetik
        System.out.println("5. Perhitungan waktu milidetik :");
        long detik = 720_000_000L;
        long Milidetik = 1000;
        int nilaiMilidetik = (int) detik * (int) Milidetik;

        System.out.println("Detik: " + detik );
        System.out.println("Nilai setelah conversi Milidetik: " + nilaiMilidetik);
        System.out.println("Data yang hilang: " + (detik - nilaiMilidetik));
    }
}

