package diger_sorular;

import java.util.Scanner;

/**
 * SORU 1: Bir öğrencinin vize ve final notlarını Scanner ile alıp
 * ortalama hesaplayan ve geçme durumunu belirten program yazın.
 * Vize %40, Final %60 etkili olsun. 60 ve üzeri geçer.
 */
public class ScannerSoru1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner nesnesi oluşturuyoruz

        System.out.print("Öğrenci adını giriniz: "); // Kullanıcıdan öğrenci adı istiyoruz
        String ogrenciAdi = scanner.nextLine(); // Tam satırı okuyarak öğrenci adını alıyoruz

        System.out.print("Vize notunu giriniz: "); // Vize notu giriş istemi
        double vizeNotu = scanner.nextDouble(); // Double tipinde vize notunu alıyoruz

        System.out.print("Final notunu giriniz: "); // Final notu giriş istemi
        double finalNotu = scanner.nextDouble(); // Double tipinde final notunu alıyoruz

        // Ortalama hesaplama: Vize %40, Final %60 etkili
        double ortalama = (vizeNotu * 0.4) + (finalNotu * 0.6);

        System.out.println("\n--- SONUÇ RAPORU ---"); // Sonuç raporu başlığı
        System.out.println("Öğrenci: " + ogrenciAdi); // Öğrenci adını yazdırıyoruz
        System.out.println("Vize Notu: " + vizeNotu); // Vize notunu gösteriyoruz
        System.out.println("Final Notu: " + finalNotu); // Final notunu gösteriyoruz
        System.out.printf("Ortalama: %.2f\n", ortalama); // Ortalamayı 2 ondalık basamakla yazdırıyoruz

        // Geçme durumu kontrolü
        if (ortalama >= 60) { // 60 ve üzeri geçer
            System.out.println("Durum: GEÇTİ"); // Başarılı mesajı
        } else {
            System.out.println("Durum: KALDI"); // Başarısız mesajı
        }

        scanner.close(); // Scanner'ı kapatıyoruz (iyi pratik)
    }
}