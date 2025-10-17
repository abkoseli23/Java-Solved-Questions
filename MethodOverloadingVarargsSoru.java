package diger_sorular;

/**
 * SORU 15: Method Overloading ve Varargs kullanarak hesap makinesi programı
 * yazın.
 * Farklı parametrelerle toplama, çarpma, ortalama hesaplama metodları olsun.
 * Varargs ile sınırsız sayıda parametre alabilsin.
 */
public class MethodOverloadingVarargsSoru {
    public static void main(String[] args) {
        System.out.println("=== GELİŞMİŞ HESAP MAKİNESİ ==="); // Program başlığı
        System.out.println("Method Overloading ve Varargs Demo"); // Alt başlık

        // METHOD OVERLOADING DEMOSTRASYONLARı

        System.out.println("\n--- METHOD OVERLOADING DEMOSTRASYONLARı ---"); // Overloading başlığı

        // Toplama işlemleri - farklı parametre sayıları
        System.out.println("\n🔢 TOPLAMA İŞLEMLERİ:"); // Toplama başlığı

        // İki sayı toplama
        int sonuc1 = topla(15, 25); // İnt overload çağrısı
        System.out.printf("topla(15, 25) = %d\n", sonuc1); // Sonuç yazdırma

        // Üç sayı toplama
        int sonuc2 = topla(10, 20, 30); // 3 parametreli overload
        System.out.printf("topla(10, 20, 30) = %d\n", sonuc2); // Sonuç yazdırma

        // Dört sayı toplama
        int sonuc3 = topla(5, 10, 15, 20); // 4 parametreli overload
        System.out.printf("topla(5, 10, 15, 20) = %d\n", sonuc3); // Sonuç yazdırma

        // Double sayılarla toplama
        double sonuc4 = topla(12.5, 17.3); // Double overload
        System.out.printf("topla(12.5, 17.3) = %.2f\n", sonuc4); // Double sonuç

        // Double üç sayı toplama
        double sonuc5 = topla(4.2, 8.7, 3.1); // 3 double parametreli
        System.out.printf("topla(4.2, 8.7, 3.1) = %.2f\n", sonuc5); // Double sonuç

        // Çarpma işlemleri - farklı parametre tipleri
        System.out.println("\n✖️ ÇARPMA İŞLEMLERİ:"); // Çarpma başlığı

        // İki sayı çarpma
        int carpimSonuc1 = carp(6, 7); // İnt çarpım
        System.out.printf("carp(6, 7) = %d\n", carpimSonuc1); // Çarpım sonucu

        // Üç sayı çarpma
        int carpimSonuc2 = carp(2, 3, 4); // 3 sayı çarpım
        System.out.printf("carp(2, 3, 4) = %d\n", carpimSonuc2); // Çarpım sonucu

        // Double çarpma
        double carpimSonuc3 = carp(2.5, 4.0); // Double çarpım
        System.out.printf("carp(2.5, 4.0) = %.2f\n", carpimSonuc3); // Double çarpım sonucu

        // Float çarpma
        float carpimSonuc4 = carp(3.5f, 2.0f); // Float çarpım
        System.out.printf("carp(3.5f, 2.0f) = %.2f\n", carpimSonuc4); // Float çarpım sonucu

        // VARARGS DEMOSTRASYONLARı

        System.out.println("\n--- VARARGS DEMOSTRASYONLARı ---"); // Varargs başlığı

        // Varargs ile toplama - sınırsız parametre
        System.out.println("\n➕ VARARGS TOPLAMA:"); // Varargs toplama başlığı

        // Farklı sayıda parametrelerle varargs toplama testi
        int varagsToplam1 = toplamVarargs(1, 2, 3, 4, 5); // 5 parametre
        System.out.printf("toplamVarargs(1, 2, 3, 4, 5) = %d\n", varagsToplam1); // Sonuç

        int varagsToplam2 = toplamVarargs(10, 20, 30, 40, 50, 60, 70); // 7 parametre
        System.out.printf("toplamVarargs(10, 20, 30, 40, 50, 60, 70) = %d\n", varagsToplam2); // Sonuç

        int varagsToplam3 = toplamVarargs(100); // Tek parametre
        System.out.printf("toplamVarargs(100) = %d\n", varagsToplam3); // Sonuç

        int varagsToplam4 = toplamVarargs(); // Parametresiz çağrı
        System.out.printf("toplamVarargs() = %d\n", varagsToplam4); // Sonuç

        // Varargs ile ortalama hesaplama
        System.out.println("\n📊 VARARGS ORTALAMA:"); // Varargs ortalama başlığı

        double ortalama1 = ortalamaHesapla(85, 92, 78, 96, 88); // 5 not ortalaması
        System.out.printf("ortalamaHesapla(85, 92, 78, 96, 88) = %.2f\n", ortalama1); // Ortalama sonuç

        double ortalama2 = ortalamaHesapla(70, 65, 80, 75, 90, 85, 88, 92); // 8 not ortalaması
        System.out.printf("ortalamaHesapla(70, 65, 80, 75, 90, 85, 88, 92) = %.2f\n", ortalama2); // Ortalama sonuç

        double ortalama3 = ortalamaHesapla(95, 100); // 2 not ortalaması
        System.out.printf("ortalamaHesapla(95, 100) = %.2f\n", ortalama3); // Ortalama sonuç

        // Varargs ile maksimum bulma
        System.out.println("\n🔝 VARARGS MAKSİMUM:"); // Varargs maksimum başlığı

        int maksimum1 = maksimumBul(45, 67, 23, 89, 34, 78); // 6 sayıdan maksimum
        System.out.printf("maksimumBul(45, 67, 23, 89, 34, 78) = %d\n", maksimum1); // Maksimum sonuç

        int maksimum2 = maksimumBul(12, 8, 25, 3, 19, 41, 7, 33, 16); // 9 sayıdan maksimum
        System.out.printf("maksimumBul(12, 8, 25, 3, 19, 41, 7, 33, 16) = %d\n", maksimum2); // Maksimum sonuç

        // String parametreli varargs
        System.out.println("\n📝 STRING VARARGS:"); // String varargs başlığı

        String birlesmis1 = stringBirlestir("Java", "Method", "Overloading"); // 3 string birleştir
        System.out.printf("stringBirlestir(\"Java\", \"Method\", \"Overloading\") = \"%s\"\n", birlesmis1); // String
                                                                                                            // sonuç

        String birlesmis2 = stringBirlestir("Programlama", "çok", "eğlenceli", "bir", "süreç"); // 5 string birleştir
        System.out.printf("stringBirlestir(\"Programlama\", \"çok\", \"eğlenceli\", \"bir\", \"süreç\") = \"%s\"\n",
                birlesmis2); // String sonuç

        // Karma kullanım - normal parametre + varargs
        System.out.println("\n🔄 KARMA KULLANIM:"); // Karma kullanım başlığı

        double agirlikliOrtalama1 = agirlikliOrtalamaHesapla("Matematik", 85, 90, 78, 95); // Ders adı + notlar
        System.out.printf("agirlikliOrtalamaHesapla(\"Matematik\", 85, 90, 78, 95) = %.2f\n", agirlikliOrtalama1); // Ağırlıklı
                                                                                                                   // ortalama

        double agirlikliOrtalama2 = agirlikliOrtalamaHesapla("Fizik", 72, 68, 81, 79, 85, 90); // Farklı not sayısı
        System.out.printf("agirlikliOrtalamaHesapla(\"Fizik\", 72, 68, 81, 79, 85, 90) = %.2f\n", agirlikliOrtalama2); // Ağırlıklı
                                                                                                                       // ortalama

        // İstatistik raporu
        System.out.println("\n--- İSTATİSTİK RAPORU ---"); // İstatistik başlığı
        istatistikRaporuOlustur(45, 67, 89, 23, 78, 92, 56, 81, 74, 88); // 10 sayı ile istatistik

        // Hesap makinesi özeti
        hesapMakinesiOzeti(); // Özet metodu çağrısı
    }

    // METHOD OVERLOADING - TOPLAMA İŞLEMLERİ

    /**
     * İki integer sayıyı toplayan metod
     */
    public static int topla(int a, int b) {
        System.out.printf("   -> İki int parametreli topla metodu çağrıldı\n"); // Hangi metod çağrıldığını göster
        return a + b; // Toplama işlemi
    }

    /**
     * Üç integer sayıyı toplayan metod
     */
    public static int topla(int a, int b, int c) {
        System.out.printf("   -> Üç int parametreli topla metodu çağrıldı\n"); // Hangi metod çağrıldığını göster
        return a + b + c; // Üç sayı toplama
    }

    /**
     * Dört integer sayıyı toplayan metod
     */
    public static int topla(int a, int b, int c, int d) {
        System.out.printf("   -> Dört int parametreli topla metodu çağrıldı\n"); // Hangi metod çağrıldığını göster
        return a + b + c + d; // Dört sayı toplama
    }

    /**
     * İki double sayıyı toplayan metod
     */
    public static double topla(double a, double b) {
        System.out.printf("   -> İki double parametreli topla metodu çağrıldı\n"); // Hangi metod çağrıldığını göster
        return a + b; // Double toplama
    }

    /**
     * Üç double sayıyı toplayan metod
     */
    public static double topla(double a, double b, double c) {
        System.out.printf("   -> Üç double parametreli topla metodu çağrıldı\n"); // Hangi metod çağrıldığını göster
        return a + b + c; // Üç double toplama
    }

    // METHOD OVERLOADING - ÇARPMA İŞLEMLERİ

    /**
     * İki integer sayıyı çarpan metod
     */
    public static int carp(int a, int b) {
        System.out.printf("   -> İki int parametreli carp metodu çağrıldı\n"); // Hangi metod çağrıldığını göster
        return a * b; // Çarpma işlemi
    }

    /**
     * Üç integer sayıyı çarpan metod
     */
    public static int carp(int a, int b, int c) {
        System.out.printf("   -> Üç int parametreli carp metodu çağrıldı\n"); // Hangi metod çağrıldığını göster
        return a * b * c; // Üç sayı çarpma
    }

    /**
     * İki double sayıyı çarpan metod
     */
    public static double carp(double a, double b) {
        System.out.printf("   -> İki double parametreli carp metodu çağrıldı\n"); // Hangi metod çağrıldığını göster
        return a * b; // Double çarpma
    }

    /**
     * İki float sayıyı çarpan metod
     */
    public static float carp(float a, float b) {
        System.out.printf("   -> İki float parametreli carp metodu çağrıldı\n"); // Hangi metod çağrıldığını göster
        return a * b; // Float çarpma
    }

    // VARARGS METODLARI

    /**
     * Varargs ile sınırsız sayıda integer toplayan metod
     */
    public static int toplamVarargs(int... sayilar) {
        System.out.printf("   -> Varargs toplamVarargs metodu çağrıldı (%d parametre)\n", sayilar.length); // Parametre
                                                                                                           // sayısı

        int toplam = 0; // Toplam değişkeni
        for (int sayi : sayilar) { // Her sayı için döngü
            toplam += sayi; // Toplama ekleme
        }
        return toplam; // Toplam döndürme
    }

    /**
     * Varargs ile ortalama hesaplayan metod
     */
    public static double ortalamaHesapla(int... notlar) {
        System.out.printf("   -> Varargs ortalamaHesapla metodu çağrıldı (%d not)\n", notlar.length); // Not sayısı

        if (notlar.length == 0) { // Parametre yoksa
            return 0.0; // Sıfır döndür
        }

        int toplam = 0; // Not toplamı
        for (int not : notlar) { // Her not için döngü
            toplam += not; // Toplama ekleme
        }

        return (double) toplam / notlar.length; // Ortalama hesaplama
    }

    /**
     * Varargs ile maksimum değer bulan metod
     */
    public static int maksimumBul(int... sayilar) {
        System.out.printf("   -> Varargs maksimumBul metodu çağrıldı (%d sayı)\n", sayilar.length); // Sayı adedi

        if (sayilar.length == 0) { // Parametre yoksa
            return Integer.MIN_VALUE; // En küçük int değeri döndür
        }

        int maksimum = sayilar[0]; // İlk değeri maksimum olarak al
        for (int sayi : sayilar) { // Her sayı için döngü
            if (sayi > maksimum) { // Mevcut sayı maksimumdan büyükse
                maksimum = sayi; // Yeni maksimum
            }
        }

        return maksimum; // Maksimum değer döndürme
    }

    /**
     * Varargs ile string birleştiren metod
     */
    public static String stringBirlestir(String... kelimeler) {
        System.out.printf("   -> Varargs stringBirlestir metodu çağrıldı (%d kelime)\n", kelimeler.length); // Kelime
                                                                                                            // sayısı

        StringBuilder sonuc = new StringBuilder(); // String birleştirme için StringBuilder

        for (int i = 0; i < kelimeler.length; i++) { // Her kelime için döngü
            sonuc.append(kelimeler[i]); // Kelimeyi ekle
            if (i < kelimeler.length - 1) { // Son kelime değilse
                sonuc.append(" "); // Boşluk ekle
            }
        }

        return sonuc.toString(); // String döndürme
    }

    /**
     * Normal parametre + varargs karma kullanım
     * Ders adı ve notları alıp ağırlıklı ortalama hesaplayan metod
     */
    public static double agirlikliOrtalamaHesapla(String dersAdi, int... notlar) {
        System.out.printf("   -> Karma metod çağrıldı: %s dersi, %d not\n", dersAdi, notlar.length); // Ders ve not
                                                                                                     // bilgisi

        if (notlar.length == 0) { // Not yoksa
            return 0.0; // Sıfır döndür
        }

        // Ağırlıklı hesaplama - son notlar daha ağırlıklı
        double agirlikliToplam = 0.0; // Ağırlıklı toplam
        double toplamAgirlik = 0.0; // Toplam ağırlık

        for (int i = 0; i < notlar.length; i++) { // Her not için döngü
            double agirlik = i + 1; // Ağırlık: 1, 2, 3, ... (sonraki notlar daha ağırlıklı)
            agirlikliToplam += notlar[i] * agirlik; // Ağırlıklı toplama ekleme
            toplamAgirlik += agirlik; // Toplam ağırlığa ekleme
        }

        return agirlikliToplam / toplamAgirlik; // Ağırlıklı ortalama
    }

    /**
     * Varargs ile kapsamlı istatistik raporu oluşturan metod
     */
    public static void istatistikRaporuOlustur(int... veriler) {
        System.out.printf("İstatistik raporu oluşturuluyor (%d veri)...\n", veriler.length); // Veri sayısı

        if (veriler.length == 0) { // Veri yoksa
            System.out.println("Analiz için veri yok!"); // Uyarı mesajı
            return; // Metoddan çık
        }

        // Temel istatistikler
        int toplam = toplamVarargs(veriler); // Varargs toplam metodu çağrısı
        double ortalama = ortalamaHesapla(veriler); // Varargs ortalama metodu çağrısı
        int maksimum = maksimumBul(veriler); // Varargs maksimum metodu çağrısı
        int minimum = minimumBul(veriler); // Minimum bulma

        // Rapor yazdırma
        System.out.println("📈 Veri Sayısı: " + veriler.length); // Veri sayısı
        System.out.println("📊 Toplam: " + toplam); // Toplam değer
        System.out.printf("📊 Ortalama: %.2f\n", ortalama); // Ortalama değer
        System.out.println("🔝 Maksimum: " + maksimum); // Maksimum değer
        System.out.println("🔻 Minimum: " + minimum); // Minimum değer
        System.out.println("📏 Aralık: " + (maksimum - minimum)); // Değer aralığı

        // Ortalamanın üstü/altı analizi
        int ortalamaUstu = 0; // Ortalama üstü sayısı
        int ortalamaAlti = 0; // Ortalama altı sayısı

        for (int veri : veriler) { // Her veri için döngü
            if (veri > ortalama) { // Ortalama üstü
                ortalamaUstu++; // Sayacı artır
            } else if (veri < ortalama) { // Ortalama altı
                ortalamaAlti++; // Sayacı artır
            }
        }

        System.out.println("⬆️ Ortalama Üstü: " + ortalamaUstu); // Ortalama üstü sayısı
        System.out.println("⬇️ Ortalama Altı: " + ortalamaAlti); // Ortalama altı sayısı
    }

    /**
     * Varargs ile minimum değer bulan yardımcı metod
     */
    private static int minimumBul(int... sayilar) {
        if (sayilar.length == 0) { // Parametre yoksa
            return Integer.MAX_VALUE; // En büyük int değeri döndür
        }

        int minimum = sayilar[0]; // İlk değeri minimum olarak al
        for (int sayi : sayilar) { // Her sayı için döngü
            if (sayi < minimum) { // Mevcut sayı minimumdan küçükse
                minimum = sayi; // Yeni minimum
            }
        }

        return minimum; // Minimum değer döndürme
    }

    /**
     * Hesap makinesi özetini yazdıran metod
     */
    public static void hesapMakinesiOzeti() {
        System.out.println("\n" + "=".repeat(50)); // Özet başlangıcı
        System.out.println("           HESAP MAKİNESİ ÖZETİ"); // Özet başlığı
        System.out.println("=".repeat(50)); // Ayırıcı çizgi

        System.out.println("📋 Method Overloading Özellikleri:"); // Overloading özellikleri
        System.out.println("   • Aynı isimde farklı parametreli metodlar"); // Özellik 1
        System.out.println("   • Parametre sayısı veya tipine göre seçim"); // Özellik 2
        System.out.println("   • Compile-time polimorfizmi"); // Özellik 3
        System.out.println("   • Kod okunabilirliğini artırır"); // Özellik 4

        System.out.println("\n📋 Varargs Özellikleri:"); // Varargs özellikleri
        System.out.println("   • Sınırsız sayıda parametre alma"); // Özellik 1
        System.out.println("   • Dizi olarak işleme"); // Özellik 2
        System.out.println("   • Metodun sonunda olmalı"); // Özellik 3
        System.out.println("   • Esneklik sağlar"); // Özellik 4

        System.out.println("\n📋 Kullanım Avantajları:"); // Avantajlar
        System.out.println("   • Kod tekrarını azaltır"); // Avantaj 1
        System.out.println("   • Farklı veri tipleri ile çalışabilir"); // Avantaj 2
        System.out.println("   • Metod çağrıları daha esnek"); // Avantaj 3
        System.out.println("   • Bakım kolaylığı sağlar"); // Avantaj 4

        System.out.println("=".repeat(50)); // Özet sonu
    }
}