package diger_sorular;

/**
 * SORU 6: Bir mağazanın günlük satış verilerini içeren dizi ile
 * haftalık analiz yapan program yazın. En yüksek ve en düşük satış günlerini,
 * hafta sonları ve hafta içi ortalamalarını bulun.
 */
public class ArraysSoru3 {
    public static void main(String[] args) {
        // Haftalık satış verileri (7 gün) - TL cinsinden
        double[] haftalikSatis = { 12500.50, 15750.25, 13200.75, 16800.00, 14300.30, 18950.80, 17650.45 };

        // Gün isimleri dizisi - index uyumu için
        String[] gunIsimleri = { "Pazartesi", "Salı", "Çarşamba", "Perşembe", "Cuma", "Cumartesi", "Pazar" };

        System.out.println("=== HAFTALIK SATIŞ ANALİZİ ==="); // Program başlığı
        System.out.println("Günlük Satış Verileri:"); // Veri başlığı

        // Günlük satış verilerini tablo halinde gösteriyoruz
        for (int i = 0; i < haftalikSatis.length; i++) {
            System.out.printf("%-10s: %,.2f TL\n", gunIsimleri[i], haftalikSatis[i]); // Hizalı yazdırma
        }

        // En yüksek ve en düşük satış günlerini buluyoruz
        double enYuksekSatis = haftalikSatis[0]; // İlk değeri en yüksek olarak alıyoruz
        double enDusukSatis = haftalikSatis[0]; // İlk değeri en düşük olarak alıyoruz
        int enYuksekIndex = 0; // En yüksek satışın hangi gün olduğu
        int enDusukIndex = 0; // En düşük satışın hangi gün olduğu

        double toplamSatis = 0; // Haftalık toplam satış

        // Tüm günleri kontrol ediyoruz
        for (int i = 0; i < haftalikSatis.length; i++) {
            double gunlukSatis = haftalikSatis[i]; // O günün satışı
            toplamSatis += gunlukSatis; // Toplama ekliyoruz

            if (gunlukSatis > enYuksekSatis) { // Mevcut gün en yüksekse
                enYuksekSatis = gunlukSatis; // Yeni en yüksek değer
                enYuksekIndex = i; // Hangi gün olduğunu kaydediyoruz
            }

            if (gunlukSatis < enDusukSatis) { // Mevcut gün en düşükse
                enDusukSatis = gunlukSatis; // Yeni en düşük değer
                enDusukIndex = i; // Hangi gün olduğunu kaydediyoruz
            }
        }

        // Haftalık ortalama hesaplıyoruz
        double haftalikOrtalama = toplamSatis / haftalikSatis.length;

        // Hafta içi ve hafta sonu ortalamalarını hesaplıyoruz
        double haftaIciToplam = 0; // Pazartesi-Cuma toplamı
        double haftaSonuToplam = 0; // Cumartesi-Pazar toplamı
        int haftaIciGunSayisi = 5; // Pazartesi'den Cuma'ya kadar
        int haftaSonuGunSayisi = 2; // Cumartesi ve Pazar

        // Hafta içi toplamı (index 0-4: Pazartesi-Cuma)
        for (int i = 0; i < 5; i++) {
            haftaIciToplam += haftalikSatis[i]; // Hafta içi günleri topluyoruz
        }

        // Hafta sonu toplamı (index 5-6: Cumartesi-Pazar)
        for (int i = 5; i < 7; i++) {
            haftaSonuToplam += haftalikSatis[i]; // Hafta sonu günleri topluyoruz
        }

        double haftaIciOrtalama = haftaIciToplam / haftaIciGunSayisi; // Hafta içi ortalama
        double haftaSonuOrtalama = haftaSonuToplam / haftaSonuGunSayisi; // Hafta sonu ortalama

        // Sonuçları yazdırıyoruz
        System.out.println("\n--- ANALİZ SONUÇLARI ---");
        System.out.printf("Haftalık Toplam Satış: %,.2f TL\n", toplamSatis); // Toplam satış
        System.out.printf("Haftalık Ortalama: %,.2f TL\n", haftalikOrtalama); // Genel ortalama

        System.out.println("\n--- EKSTREM DEĞERLER ---");
        System.out.printf("En Yüksek Satış: %,.2f TL (%s)\n",
                enYuksekSatis, gunIsimleri[enYuksekIndex]); // En yüksek gün
        System.out.printf("En Düşük Satış: %,.2f TL (%s)\n",
                enDusukSatis, gunIsimleri[enDusukIndex]); // En düşük gün

        // Fark hesaplaması
        double fark = enYuksekSatis - enDusukSatis;
        System.out.printf("Fark: %,.2f TL\n", fark); // En yüksek ile en düşük arasındaki fark

        System.out.println("\n--- HAFTA İÇİ / HAFTA SONU KARŞILAŞTIRMA ---");
        System.out.printf("Hafta İçi Ortalama: %,.2f TL\n", haftaIciOrtalama); // Hafta içi ort.
        System.out.printf("Hafta Sonu Ortalama: %,.2f TL\n", haftaSonuOrtalama); // Hafta sonu ort.

        // Hafta sonu hafta içi karşılaştırması
        if (haftaSonuOrtalama > haftaIciOrtalama) {
            double artisYuzdesi = ((haftaSonuOrtalama - haftaIciOrtalama) / haftaIciOrtalama) * 100;
            System.out.printf("Hafta sonu satışları hafta içine göre %%%.1f daha yüksek\n", artisYuzdesi);
        } else {
            double azalisYuzdesi = ((haftaIciOrtalama - haftaSonuOrtalama) / haftaIciOrtalama) * 100;
            System.out.printf("Hafta içi satışları hafta sonuna göre %%%.1f daha yüksek\n", azalisYuzdesi);
        }

        // Hedef analizi (haftalık ortalama üstü günler)
        System.out.println("\n--- HEDEF ANALİZİ ---");
        System.out.println("Haftalık ortalama üstü performans gösteren günler:");
        for (int i = 0; i < haftalikSatis.length; i++) {
            if (haftalikSatis[i] > haftalikOrtalama) { // Ortalama üstü mü
                double fazlalik = haftalikSatis[i] - haftalikOrtalama; // Ortalamadan ne kadar fazla
                System.out.printf("- %s: +%,.2f TL\n", gunIsimleri[i], fazlalik);
            }
        }
    }
}