package diger_sorular;

import java.util.Scanner;

/**
 * SORU 2: Kullanıcıdan yaş ve gelir bilgilerini alıp
 * kredi başvurusunun uygun olup olmadığını kontrol eden program yazın.
 * Şartlar: 18 yaş üstü ve aylık gelir 5000 TL üzeri kredi alabilir.
 */
public class ScannerSoru2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner nesnesi oluşturuyoruz

        System.out.print("Adınızı ve soyadınızı giriniz: "); // Tam ad bilgisi istiyoruz
        String tamAd = scanner.nextLine(); // nextLine ile boşluklu isim alabiliyoruz

        System.out.print("Yaşınızı giriniz: "); // Yaş bilgisi istiyoruz
        int yas = scanner.nextInt(); // Integer tipinde yaş değerini alıyoruz

        System.out.print("Aylık gelirinizi (TL) giriniz: "); // Gelir bilgisi istiyoruz
        double aylikGelir = scanner.nextDouble(); // Double tipinde gelir değerini alıyoruz

        System.out.println("\n--- KREDİ BAŞVURU DEĞERLENDİRMESİ ---"); // Başlık
        System.out.println("Başvuran: " + tamAd); // Başvuran kişinin adını yazdırıyoruz
        System.out.println("Yaş: " + yas); // Yaş bilgisini gösteriyoruz
        System.out.println("Aylık Gelir: " + aylikGelir + " TL"); // Gelir bilgisini gösteriyoruz

        // Kredi uygunluk kontrolü - İki şart da sağlanmalı
        if (yas >= 18 && aylikGelir >= 5000) { // Yaş 18+ VE gelir 5000+ olmalı
            System.out.println("\n✓ KREDİ BAŞVURUNUZ ONAYLANDI!"); // Onay mesajı

            // Kredi limitini gelirin 10 katı olarak hesaplıyoruz
            double krediLimiti = aylikGelir * 10;
            System.out.printf("Kredi Limitiniz: %.2f TL\n", krediLimiti); // Limit gösterimi
        } else {
            System.out.println("\n✗ KREDİ BAŞVURUNUZ REDDEDİLDİ!"); // Red mesajı

            // Red nedenlerini tek tek kontrol ediyoruz
            if (yas < 18) {
                System.out.println("Red Nedeni: Yaş 18'den küçük"); // Yaş sorunu
            }
            if (aylikGelir < 5000) {
                System.out.println("Red Nedeni: Aylık gelir 5000 TL'den az"); // Gelir sorunu
            }
        }

        scanner.close(); // Scanner'ı kapatarak bellek sızıntısını önlüyoruz
    }
}