package diger_sorular;

import java.util.Scanner;

/**
 * SORU 3: Kullanıcıdan ürün bilgilerini alıp fatura hesaplayan program yazın.
 * Kullanıcı istediği kadar ürün ekleyebilsin ve toplam tutarı KDV ile birlikte
 * göstersin.
 * KDV oranı %20 olsun.
 */
public class ScannerSoru3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner nesnesi oluşturuyoruz

        System.out.println("=== FATURA OLUŞTURMA SİSTEMİ ==="); // Program başlığı
        System.out.print("Müşteri adını giriniz: "); // Müşteri bilgisi istiyoruz
        String musteriAdi = scanner.nextLine(); // Tam müşteri adını alıyoruz

        double toplamTutar = 0.0; // Toplam tutarı sıfırlıyoruz
        int urunSayisi = 0; // Ürün sayacını başlatıyoruz
        String devamMi; // Devam etmek isteyip istemediğini kontrol için

        System.out.println("\nÜrün bilgilerini giriniz:"); // Ürün giriş başlığı

        // Kullanıcı 'hayır' diyene kadar döngü devam eder
        do {
            urunSayisi++; // Ürün sayısını artırıyoruz
            System.out.println("\n--- " + urunSayisi + ". ÜRÜN ---"); // Ürün numarası

            System.out.print("Ürün adı: "); // Ürün adı istiyoruz
            String urunAdi = scanner.nextLine(); // Ürün adını alıyoruz

            System.out.print("Birim fiyat (TL): "); // Birim fiyat istiyoruz
            double birimFiyat = scanner.nextDouble(); // Double tipinde fiyat alıyoruz

            System.out.print("Adet: "); // Ürün adedi istiyoruz
            int adet = scanner.nextInt(); // Integer tipinde adet alıyoruz
            scanner.nextLine(); // nextInt'ten sonra kalan enter karakterini temizliyoruz

            double urunTutari = birimFiyat * adet; // Ürünün toplam tutarını hesaplıyoruz
            toplamTutar += urunTutari; // Genel toplama ekliyoruz

            // Ürün detayını gösteriyoruz
            System.out.printf("%s - %.2f TL x %d = %.2f TL\n",
                    urunAdi, birimFiyat, adet, urunTutari);

            System.out.print("\nBaşka ürün eklemek istiyor musunuz? (evet/hayır): ");
            devamMi = scanner.nextLine().toLowerCase(); // Küçük harfe çeviriyoruz

        } while (devamMi.equals("evet") || devamMi.equals("e")); // "evet" veya "e" girerse devam

        // Fatura hesaplamaları
        double kdvTutari = toplamTutar * 0.20; // %20 KDV hesaplıyoruz
        double genelToplam = toplamTutar + kdvTutari; // KDV dahil toplam

        // Fatura çıktısı
        System.out.println("\n" + "=".repeat(40)); // Ayırıcı çizgi
        System.out.println("           FATURA");
        System.out.println("=".repeat(40));
        System.out.println("Müşteri: " + musteriAdi); // Müşteri adını yazdırıyoruz
        System.out.println("Toplam Ürün Sayısı: " + urunSayisi); // Ürün sayısını gösteriyoruz
        System.out.printf("Ara Toplam: %.2f TL\n", toplamTutar); // KDV'siz tutar
        System.out.printf("KDV (%%20): %.2f TL\n", kdvTutari); // KDV tutarı
        System.out.println("-".repeat(40)); // Alt çizgi
        System.out.printf("GENEL TOPLAM: %.2f TL\n", genelToplam); // Final tutar
        System.out.println("=".repeat(40)); // Kapanış çizgisi

        scanner.close(); // Scanner'ı kapatıyoruz
    }
}