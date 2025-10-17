package diger_sorular;

/**
 * SORU 11: Geometrik şekillerin alan ve çevre hesaplamalarını
 * farklı metodlarla yapan program yazın. Daire, kare, dikdörtgen ve
 * üçgen için hesaplamalar yapın.
 */
public class MethodsSoru1 {
    public static void main(String[] args) {
        System.out.println("=== GEOMETRİK ŞEKİLLER HESAPLAMA SİSTEMİ ==="); // Program başlığı

        // Daire hesaplamaları
        System.out.println("\n--- DAİRE HESAPLAMALARI ---"); // Daire başlığı
        double yaricap = 5.0; // Daire yarıçapı

        double daireAlani = daireAlanHesapla(yaricap); // Daire alanı metodu çağrısı
        double daireCevresi = daireCevreHesapla(yaricap); // Daire çevresi metodu çağrısı

        System.out.printf("Yarıçap: %.1f birim\n", yaricap); // Yarıçap yazdırma
        System.out.printf("Alan: %.2f birim²\n", daireAlani); // Alan yazdırma
        System.out.printf("Çevre: %.2f birim\n", daireCevresi); // Çevre yazdırma

        // Kare hesaplamaları
        System.out.println("\n--- KARE HESAPLAMALARI ---"); // Kare başlığı
        double kenar = 4.0; // Kare kenar uzunluğu

        double kareAlani = kareAlanHesapla(kenar); // Kare alanı metodu çağrısı
        double kareCevresi = kareCevreHesapla(kenar); // Kare çevresi metodu çağrısı
        double kareKosegeni = kareKosegenHesapla(kenar); // Kare köşegeni metodu çağrısı

        System.out.printf("Kenar: %.1f birim\n", kenar); // Kenar yazdırma
        System.out.printf("Alan: %.2f birim²\n", kareAlani); // Alan yazdırma
        System.out.printf("Çevre: %.2f birim\n", kareCevresi); // Çevre yazdırma
        System.out.printf("Köşegen: %.2f birim\n", kareKosegeni); // Köşegen yazdırma

        // Dikdörtgen hesaplamaları
        System.out.println("\n--- DİKDÖRTGEN HESAPLAMALARI ---"); // Dikdörtgen başlığı
        double uzunKenar = 8.0; // Dikdörtgen uzun kenar
        double kisaKenar = 5.0; // Dikdörtgen kısa kenar

        double dikdortgenAlani = dikdortgenAlanHesapla(uzunKenar, kisaKenar); // Alan metodu çağrısı
        double dikdortgenCevresi = dikdortgenCevreHesapla(uzunKenar, kisaKenar); // Çevre metodu çağrısı
        double dikdortgenKosegeni = dikdortgenKosegenHesapla(uzunKenar, kisaKenar); // Köşegen metodu çağrısı

        System.out.printf("Uzun Kenar: %.1f birim\n", uzunKenar); // Uzun kenar yazdırma
        System.out.printf("Kısa Kenar: %.1f birim\n", kisaKenar); // Kısa kenar yazdırma
        System.out.printf("Alan: %.2f birim²\n", dikdortgenAlani); // Alan yazdırma
        System.out.printf("Çevre: %.2f birim\n", dikdortgenCevresi); // Çevre yazdırma
        System.out.printf("Köşegen: %.2f birim\n", dikdortgenKosegeni); // Köşegen yazdırma

        // Üçgen hesaplamaları
        System.out.println("\n--- ÜÇGEN HESAPLAMALARI ---"); // Üçgen başlığı
        double kenar1 = 3.0; // Üçgen ilk kenar
        double kenar2 = 4.0; // Üçgen ikinci kenar
        double kenar3 = 5.0; // Üçgen üçüncü kenar

        // Üçgen geçerliliği kontrolü
        if (ucgenGecerliMi(kenar1, kenar2, kenar3)) { // Geçerlilik kontrol metodu
            double ucgenAlani = ucgenAlanHesapla(kenar1, kenar2, kenar3); // Alan metodu çağrısı
            double ucgenCevresi = ucgenCevreHesapla(kenar1, kenar2, kenar3); // Çevre metodu çağrısı
            String ucgenTuru = ucgenTuruBelirle(kenar1, kenar2, kenar3); // Türü belirleme metodu

            System.out.printf("Kenarlar: %.1f, %.1f, %.1f birim\n", kenar1, kenar2, kenar3); // Kenarlar
            System.out.printf("Alan: %.2f birim²\n", ucgenAlani); // Alan yazdırma
            System.out.printf("Çevre: %.2f birim\n", ucgenCevresi); // Çevre yazdırma
            System.out.printf("Üçgen Türü: %s\n", ucgenTuru); // Türü yazdırma
        } else {
            System.out.println("Bu kenar uzunlukları geçerli bir üçgen oluşturmaz!"); // Hata mesajı
        }

        // Karşılaştırma analizleri
        System.out.println("\n--- ŞEKIL KARŞILAŞTIRMALARI ---"); // Karşılaştırma başlığı

        // En büyük alan karşılaştırması
        double enBuyukAlan = Math.max(Math.max(daireAlani, kareAlani),
                Math.max(dikdortgenAlani, ucgenAlanHesapla(kenar1, kenar2, kenar3)));

        System.out.printf("En büyük alan: %.2f birim²\n", enBuyukAlan); // En büyük alan

        // Alan sıralaması yapıyoruz
        alanSiralamaGoster(daireAlani, kareAlani, dikdortgenAlani,
                ucgenAlanHesapla(kenar1, kenar2, kenar3)); // Sıralama metodu çağrısı

        // Şekil önerileri
        System.out.println("\n--- ŞEKİL ÖNERİLERİ ---"); // Öneri başlığı
        sekilOnerisiVer(daireAlani, kareAlani, dikdortgenAlani,
                ucgenAlanHesapla(kenar1, kenar2, kenar3)); // Öneri metodu çağrısı
    }

    /**
     * Daire alanını hesaplayan metod
     * Alan = π × r²
     */
    public static double daireAlanHesapla(double yaricap) {
        return Math.PI * yaricap * yaricap; // π × r² formülü
    }

    /**
     * Daire çevresini hesaplayan metod
     * Çevre = 2 × π × r
     */
    public static double daireCevreHesapla(double yaricap) {
        return 2 * Math.PI * yaricap; // 2πr formülü
    }

    /**
     * Kare alanını hesaplayan metod
     * Alan = kenar²
     */
    public static double kareAlanHesapla(double kenar) {
        return kenar * kenar; // kenar² formülü
    }

    /**
     * Kare çevresini hesaplayan metod
     * Çevre = 4 × kenar
     */
    public static double kareCevreHesapla(double kenar) {
        return 4 * kenar; // 4 × kenar formülü
    }

    /**
     * Kare köşegenini hesaplayan metod
     * Köşegen = kenar × √2
     */
    public static double kareKosegenHesapla(double kenar) {
        return kenar * Math.sqrt(2); // kenar × √2 formülü
    }

    /**
     * Dikdörtgen alanını hesaplayan metod
     * Alan = uzunluk × genişlik
     */
    public static double dikdortgenAlanHesapla(double uzunluk, double genislik) {
        return uzunluk * genislik; // uzunluk × genişlik formülü
    }

    /**
     * Dikdörtgen çevresini hesaplayan metod
     * Çevre = 2 × (uzunluk + genişlik)
     */
    public static double dikdortgenCevreHesapla(double uzunluk, double genislik) {
        return 2 * (uzunluk + genislik); // 2(u + g) formülü
    }

    /**
     * Dikdörtgen köşegenini hesaplayan metod
     * Köşegen = √(uzunluk² + genişlik²)
     */
    public static double dikdortgenKosegenHesapla(double uzunluk, double genislik) {
        return Math.sqrt(uzunluk * uzunluk + genislik * genislik); // Pisagor teoremi
    }

    /**
     * Üçgenin geçerli olup olmadığını kontrol eden metod
     * Üçgen eşitsizliği: Her iki kenarın toplamı üçüncü kenardan büyük olmalı
     */
    public static boolean ucgenGecerliMi(double a, double b, double c) {
        return (a + b > c) && (a + c > b) && (b + c > a); // Üçgen eşitsizliği kontrolü
    }

    /**
     * Üçgen alanını Heron formülü ile hesaplayan metod
     * s = (a + b + c) / 2, Alan = √[s(s-a)(s-b)(s-c)]
     */
    public static double ucgenAlanHesapla(double a, double b, double c) {
        double s = (a + b + c) / 2; // Yarı çevre hesaplama
        return Math.sqrt(s * (s - a) * (s - b) * (s - c)); // Heron formülü
    }

    /**
     * Üçgen çevresini hesaplayan metod
     * Çevre = a + b + c
     */
    public static double ucgenCevreHesapla(double a, double b, double c) {
        return a + b + c; // Kenarların toplamı
    }

    /**
     * Üçgenin türünü belirleyen metod
     * Eşkenar, ikizkenar veya çeşitkenar
     */
    public static String ucgenTuruBelirle(double a, double b, double c) {
        if (a == b && b == c) { // Tüm kenarlar eşitse
            return "Eşkenar Üçgen"; // Eşkenar
        } else if (a == b || b == c || a == c) { // İki kenar eşitse
            return "İkizkenar Üçgen"; // İkizkenar
        } else {
            return "Çeşitkenar Üçgen"; // Hiçbiri eşit değilse çeşitkenar
        }
    }

    /**
     * Alan sıralamasını gösteren metod
     */
    public static void alanSiralamaGoster(double daireAlan, double kareAlan,
            double dikdortgenAlan, double ucgenAlan) {
        System.out.println("Alan büyüklüğü sıralaması (büyükten küçüğe):"); // Sıralama başlığı

        // Basit sıralama yapmak için karşılaştırma
        if (daireAlan >= kareAlan && daireAlan >= dikdortgenAlan && daireAlan >= ucgenAlan) {
            System.out.printf("1. Daire: %.2f birim²\n", daireAlan); // Daire en büyük
        } else if (kareAlan >= daireAlan && kareAlan >= dikdortgenAlan && kareAlan >= ucgenAlan) {
            System.out.printf("1. Kare: %.2f birim²\n", kareAlan); // Kare en büyük
        } else if (dikdortgenAlan >= daireAlan && dikdortgenAlan >= kareAlan && dikdortgenAlan >= ucgenAlan) {
            System.out.printf("1. Dikdörtgen: %.2f birim²\n", dikdortgenAlan); // Dikdörtgen en büyük
        } else {
            System.out.printf("1. Üçgen: %.2f birim²\n", ucgenAlan); // Üçgen en büyük
        }
    }

    /**
     * Kullanım alanına göre şekil önerisi veren metod
     */
    public static void sekilOnerisiVer(double daireAlan, double kareAlan,
            double dikdortgenAlan, double ucgenAlan) {
        System.out.println("Kullanım alanı önerileri:"); // Öneri başlığı

        // En büyük alanlı şekle göre öneri
        if (daireAlan > kareAlan && daireAlan > dikdortgenAlan && daireAlan > ucgenAlan) {
            System.out.println("- Daire: Park alanları, yuvarlak havuzlar için ideal"); // Daire önerisi
        }

        if (kareAlan > daireAlan || Math.abs(kareAlan - daireAlan) < 0.1) { // Kare büyük veya eşitse
            System.out.println("- Kare: Oda tasarımı, karo döşeme için uygun"); // Kare önerisi
        }

        if (dikdortgenAlan > 15.0) { // Dikdörtgen belirli bir büyüklükteyse
            System.out.println("- Dikdörtgen: Masa, televizyon ekranı için ideal"); // Dikdörtgen önerisi
        }

        System.out.println("- Üçgen: Çatı tasarımı, dekoratif öğeler için uygundur"); // Üçgen önerisi
    }
}