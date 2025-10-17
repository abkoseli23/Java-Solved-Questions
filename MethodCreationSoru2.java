package diger_sorular;

import java.util.Random;

/**
 * SORU 14: Bir çiftliğin günlük hayvan bakım sistemini simüle eden program
 * yazın.
 * Farklı hayvan türleri için beslenme, sağlık kontrolü ve üretim takibi
 * metodları olsun.
 */
public class MethodCreationSoru2 {

    // Hayvan sayıları - global değişkenler
    private static int inekSayisi = 25; // Çiftlikteki inek sayısı
    private static int tavukSayisi = 150; // Çiftlikteki tavuk sayısı
    private static int koyunSayisi = 40; // Çiftlikteki koyun sayısı
    private static int keciSayisi = 20; // Çiftlikteki keçi sayısı

    // Günlük üretim değişkenleri
    private static double gunlukSutUretimi = 0.0; // Günlük süt üretimi (litre)
    private static int gunlukYumurtaUretimi = 0; // Günlük yumurta üretimi (adet)
    private static double gunlukYunUretimi = 0.0; // Günlük yün üretimi (kg)

    // Maliyet değişkenleri
    private static double gunlukYemMaliyeti = 0.0; // Günlük yem maliyeti
    private static double gunlukBakimMaliyeti = 0.0; // Günlük bakım maliyeti

    public static void main(String[] args) {
        System.out.println("=== ÇİFTLİK YÖNETİM SİSTEMİ ==="); // Program başlığı
        System.out.println("Günlük Hayvan Bakım ve Üretim Takibi"); // Alt başlık

        // Çiftlik durumunu göster
        ciftlikDurumuGoster(); // Çiftlik durumu metodu

        // Günlük bakım rutinini başlat
        gunlukBakimRutininiBaslat(); // Bakım rutini metodu

        // Beslenme işlemleri
        tumHayvanlariBesin(); // Beslenme metodu

        // Sağlık kontrolleri
        saglikKontrolleriniYap(); // Sağlık kontrol metodu

        // Üretim hesaplamaları
        gunlukUretimHesapla(); // Üretim hesaplama metodu

        // Maliyet analizleri
        maliyetAnaliziYap(); // Maliyet analizi metodu

        // Gelir hesaplamaları
        gelirHesaplamalariYap(); // Gelir hesaplama metodu

        // Günlük rapor
        gunlukRaporOlustur(); // Rapor oluşturma metodu

        // Çiftlik önerileri
        ciftlikOnerileriniVer(); // Öneri metodu
    }

    /**
     * Çiftlik durumunu gösteren metod
     */
    public static void ciftlikDurumuGoster() {
        System.out.println("\n--- ÇİFTLİK DURUM RAPORU ---"); // Durum başlığı

        int toplamHayvan = toplamHayvanSayisiniHesapla(); // Toplam hayvan hesaplama

        System.out.printf("🐄 İnek: %d baş\n", inekSayisi); // İnek sayısı
        System.out.printf("🐔 Tavuk: %d adet\n", tavukSayisi); // Tavuk sayısı
        System.out.printf("🐑 Koyun: %d baş\n", koyunSayisi); // Koyun sayısı
        System.out.printf("🐐 Keçi: %d baş\n", keciSayisi); // Keçi sayısı
        System.out.println("-".repeat(25)); // Ayırıcı çizgi
        System.out.printf("Toplam Hayvan: %d\n", toplamHayvan); // Toplam hayvan

        // Çiftlik kapasitesi analizi
        ciftlikKapasitesiAnalizi(); // Kapasite analizi metodu
    }

    /**
     * Toplam hayvan sayısını hesaplayan metod
     */
    public static int toplamHayvanSayisiniHesapla() {
        return inekSayisi + tavukSayisi + koyunSayisi + keciSayisi; // Toplam hesaplama
    }

    /**
     * Çiftlik kapasitesi analizini yapan metod
     */
    public static void ciftlikKapasitesiAnalizi() {
        int maksimumKapasite = 300; // Çiftlik maksimum kapasitesi
        int mevcutHayvan = toplamHayvanSayisiniHesapla(); // Mevcut hayvan sayısı
        double dolulukOrani = ((double) mevcutHayvan / maksimumKapasite) * 100; // Doluluk oranı

        System.out.printf("Çiftlik Doluluk Oranı: %.1f%%\n", dolulukOrani); // Doluluk yazdırma

        if (dolulukOrani > 90) { // %90'ın üzerinde
            System.out.println("⚠️ Kapasite kritik seviyede!"); // Uyarı mesajı
        } else if (dolulukOrani > 75) { // %75-90 arası
            System.out.println("📊 Kapasite yüksek seviyede"); // Bilgi mesajı
        } else { // %75'in altı
            System.out.println("✅ Kapasite uygun seviyede"); // Olumlu mesaj
        }
    }

    /**
     * Günlük bakım rutinini başlatan metod
     */
    public static void gunlukBakimRutininiBaslat() {
        System.out.println("\n--- GÜNLÜK BAKIM RUTİNİ ---"); // Bakım başlığı
        System.out.println("Bakım rutini başlatılıyor..."); // Başlatma mesajı

        // Her hayvan türü için bakım
        inekBakimi(); // İnek bakım metodu
        tavukBakimi(); // Tavuk bakım metodu
        koyunBakimi(); // Koyun bakım metodu
        keciBakimi(); // Keçi bakım metodu

        System.out.println("✅ Tüm hayvanların bakımı tamamlandı!"); // Tamamlanma mesajı
    }

    /**
     * İnek bakımını yapan metod
     */
    public static void inekBakimi() {
        System.out.printf("🐄 %d inek için bakım yapılıyor...\n", inekSayisi); // İnek bakım mesajı

        // İnek bakım maliyeti hesaplama
        double inekBakimMaliyeti = inekSayisi * 25.0; // Her inek için 25 TL
        gunlukBakimMaliyeti += inekBakimMaliyeti; // Genel maliyete ekle

        System.out.printf("   - Ahır temizliği ve sağım hazırlığı\n"); // Bakım detayı
        System.out.printf("   - Bakım maliyeti: %.2f TL\n", inekBakimMaliyeti); // Maliyet
    }

    /**
     * Tavuk bakımını yapan metod
     */
    public static void tavukBakimi() {
        System.out.printf("🐔 %d tavuk için bakım yapılıyor...\n", tavukSayisi); // Tavuk bakım mesajı

        // Tavuk bakım maliyeti hesaplama
        double tavukBakimMaliyeti = tavukSayisi * 1.5; // Her tavuk için 1.5 TL
        gunlukBakimMaliyeti += tavukBakimMaliyeti; // Genel maliyete ekle

        System.out.printf("   - Kümes temizliği ve yumurta toplama\n"); // Bakım detayı
        System.out.printf("   - Bakım maliyeti: %.2f TL\n", tavukBakimMaliyeti); // Maliyet
    }

    /**
     * Koyun bakımını yapan metod
     */
    public static void koyunBakimi() {
        System.out.printf("🐑 %d koyun için bakım yapılıyor...\n", koyunSayisi); // Koyun bakım mesajı

        // Koyun bakım maliyeti hesaplama
        double koyunBakimMaliyeti = koyunSayisi * 8.0; // Her koyun için 8 TL
        gunlukBakimMaliyeti += koyunBakimMaliyeti; // Genel maliyete ekle

        System.out.printf("   - Ağıl temizliği ve yün kontro/ü\n"); // Bakım detayı
        System.out.printf("   - Bakım maliyeti: %.2f TL\n", koyunBakimMaliyeti); // Maliyet
    }

    /**
     * Keçi bakımını yapan metod
     */
    public static void keciBakimi() {
        System.out.printf("🐐 %d keçi için bakım yapılıyor...\n", keciSayisi); // Keçi bakım mesajı

        // Keçi bakım maliyeti hesaplama
        double keciBakimMaliyeti = keciSayisi * 12.0; // Her keçi için 12 TL
        gunlukBakimMaliyeti += keciBakimMaliyeti; // Genel maliyete ekle

        System.out.printf("   - Ağıl temizliği ve sağım hazırlığı\n"); // Bakım detayı
        System.out.printf("   - Bakım maliyeti: %.2f TL\n", keciBakimMaliyeti); // Maliyet
    }

    /**
     * Tüm hayvanları besleyen metod
     */
    public static void tumHayvanlariBesin() {
        System.out.println("\n--- BESLENME İŞLEMLERİ ---"); // Beslenme başlığı

        // Her hayvan türü için beslenme
        inekleriBesin(); // İnek beslenme metodu
        tavuklariBesin(); // Tavuk beslenme metodu
        koyunlariBesin(); // Koyun beslenme metodu
        kecileriBesin(); // Keçi beslenme metodu

        System.out.printf("Toplam Günlük Yem Maliyeti: %.2f TL\n", gunlukYemMaliyeti); // Toplam yem maliyeti
    }

    /**
     * İnekleri besleyen metod
     */
    public static void inekleriBesin() {
        double inekYemMiktari = inekSayisi * 20.0; // Her inek için 20 kg yem
        double inekYemMaliyeti = inekYemMiktari * 3.5; // Kg başına 3.5 TL

        gunlukYemMaliyeti += inekYemMaliyeti; // Genel maliyete ekle

        System.out.printf("🐄 İnekler: %.1f kg yem, %.2f TL\n", inekYemMiktari, inekYemMaliyeti); // İnek yem bilgisi
    }

    /**
     * Tavukları besleyen metod
     */
    public static void tavuklariBesin() {
        double tavukYemMiktari = tavukSayisi * 0.15; // Her tavuk için 150 gr yem
        double tavukYemMaliyeti = tavukYemMiktari * 4.0; // Kg başına 4 TL

        gunlukYemMaliyeti += tavukYemMaliyeti; // Genel maliyete ekle

        System.out.printf("🐔 Tavuklar: %.1f kg yem, %.2f TL\n", tavukYemMiktari, tavukYemMaliyeti); // Tavuk yem
                                                                                                     // bilgisi
    }

    /**
     * Koyunları besleyen metod
     */
    public static void koyunlariBesin() {
        double koyunYemMiktari = koyunSayisi * 2.5; // Her koyun için 2.5 kg yem
        double koyunYemMaliyeti = koyunYemMiktari * 2.8; // Kg başına 2.8 TL

        gunlukYemMaliyeti += koyunYemMaliyeti; // Genel maliyete ekle

        System.out.printf("🐑 Koyunlar: %.1f kg yem, %.2f TL\n", koyunYemMiktari, koyunYemMaliyeti); // Koyun yem
                                                                                                     // bilgisi
    }

    /**
     * Keçileri besleyen metod
     */
    public static void kecileriBesin() {
        double keciYemMiktari = keciSayisi * 3.0; // Her keçi için 3 kg yem
        double keciYemMaliyeti = keciYemMiktari * 3.2; // Kg başına 3.2 TL

        gunlukYemMaliyeti += keciYemMaliyeti; // Genel maliyete ekle

        System.out.printf("🐐 Keçiler: %.1f kg yem, %.2f TL\n", keciYemMiktari, keciYemMaliyeti); // Keçi yem bilgisi
    }

    /**
     * Sağlık kontrollerini yapan metod
     */
    public static void saglikKontrolleriniYap() {
        System.out.println("\n--- SAĞLIK KONTROLLERİ ---"); // Sağlık başlığı

        // Rastgele sağlık durumu oluşturma
        Random random = new Random(); // Rastgele sayı üretici

        int hastaneGidenHayvan = random.nextInt(5) + 1; // 1-5 arası hasta hayvan
        double veterinerUcreti = hastaneGidenHayvan * 150.0; // Hayvan başına 150 TL

        System.out.printf("Veteriner kontrolü gereken hayvan: %d\n", hastaneGidenHayvan); // Hasta sayısı
        System.out.printf("Veteriner ücreti: %.2f TL\n", veterinerUcreti); // Veteriner ücreti

        gunlukBakimMaliyeti += veterinerUcreti; // Genel maliyete ekle

        // Sağlık raporu
        saglikRaporuOlustur(hastaneGidenHayvan); // Sağlık raporu metodu
    }

    /**
     * Sağlık raporu oluşturan metod
     */
    public static void saglikRaporuOlustur(int hastaSayisi) {
        int toplamHayvan = toplamHayvanSayisiniHesapla(); // Toplam hayvan
        double saglikOrani = ((double) (toplamHayvan - hastaSayisi) / toplamHayvan) * 100; // Sağlık oranı

        System.out.printf("Çiftlik Sağlık Oranı: %.1f%%\n", saglikOrani); // Sağlık oranı yazdırma

        if (saglikOrani >= 95) { // %95 ve üzeri
            System.out.println("💚 Çiftlik sağlık durumu mükemmel!"); // Mükemmel durum
        } else if (saglikOrani >= 90) { // %90-94 arası
            System.out.println("💛 Çiftlik sağlık durumu iyi"); // İyi durum
        } else { // %90'ın altı
            System.out.println("❤️ Sağlık durumu izlenmeli"); // Dikkat durumu
        }
    }

    /**
     * Günlük üretim hesaplayan metod
     */
    public static void gunlukUretimHesapla() {
        System.out.println("\n--- GÜNLÜK ÜRETİM HESAPLAMA ---"); // Üretim başlığı

        // Süt üretimi hesaplama
        sutUretimiHesapla(); // Süt üretim metodu

        // Yumurta üretimi hesaplama
        yumurtaUretimiHesapla(); // Yumurta üretim metodu

        // Yün üretimi hesaplama
        yunUretimiHesapla(); // Yün üretim metodu

        // Toplam üretim özeti
        uretimOzetiniGoster(); // Üretim özet metodu
    }

    /**
     * Süt üretimini hesaplayan metod
     */
    public static void sutUretimiHesapla() {
        // İnek süt üretimi (günlük ortalama 20 litre/inek)
        double inekSutUretimi = inekSayisi * 20.0; // İneklerden süt

        // Keçi süt üretimi (günlük ortalama 3 litre/keçi)
        double keciSutUretimi = keciSayisi * 3.0; // Keçilerden süt

        gunlukSutUretimi = inekSutUretimi + keciSutUretimi; // Toplam süt

        System.out.printf("🥛 İnek Sütü: %.1f litre\n", inekSutUretimi); // İnek süt
        System.out.printf("🥛 Keçi Sütü: %.1f litre\n", keciSutUretimi); // Keçi süt
        System.out.printf("🥛 Toplam Süt Üretimi: %.1f litre\n", gunlukSutUretimi); // Toplam süt
    }

    /**
     * Yumurta üretimini hesaplayan metod
     */
    public static void yumurtaUretimiHesapla() {
        // Tavuk yumurta üretimi (ortalama %80 verimlilik)
        gunlukYumurtaUretimi = (int) (tavukSayisi * 0.8); // %80 verimlilik

        System.out.printf("🥚 Günlük Yumurta Üretimi: %d adet\n", gunlukYumurtaUretimi); // Yumurta üretimi
    }

    /**
     * Yün üretimini hesaplayan metod
     */
    public static void yunUretimiHesapla() {
        // Koyun yün üretimi (günlük yaklaşık 50 gr/koyun)
        gunlukYunUretimi = koyunSayisi * 0.05; // Günlük 50 gr = 0.05 kg

        System.out.printf("🧶 Günlük Yün Üretimi: %.2f kg\n", gunlukYunUretimi); // Yün üretimi
    }

    /**
     * Üretim özetini gösteren metod
     */
    public static void uretimOzetiniGoster() {
        System.out.println("\n--- ÜRETİM ÖZETİ ---"); // Özet başlığı
        System.out.printf("Süt: %.1f litre\n", gunlukSutUretimi); // Süt özet
        System.out.printf("Yumurta: %d adet\n", gunlukYumurtaUretimi); // Yumurta özet
        System.out.printf("Yün: %.2f kg\n", gunlukYunUretimi); // Yün özet
    }

    /**
     * Maliyet analizini yapan metod
     */
    public static void maliyetAnaliziYap() {
        System.out.println("\n--- MALİYET ANALİZİ ---"); // Maliyet başlığı

        double toplamMaliyet = gunlukYemMaliyeti + gunlukBakimMaliyeti; // Toplam maliyet

        System.out.printf("Yem Maliyeti: %.2f TL\n", gunlukYemMaliyeti); // Yem maliyeti
        System.out.printf("Bakım Maliyeti: %.2f TL\n", gunlukBakimMaliyeti); // Bakım maliyeti
        System.out.println("-".repeat(25)); // Ayırıcı çizgi
        System.out.printf("Toplam Günlük Maliyet: %.2f TL\n", toplamMaliyet); // Toplam maliyet

        // Hayvan başına maliyet
        double hayvanBasinaMaliyet = toplamMaliyet / toplamHayvanSayisiniHesapla(); // Hayvan başına
        System.out.printf("Hayvan Başına Maliyet: %.2f TL\n", hayvanBasinaMaliyet); // Hayvan başına maliyet
    }

    /**
     * Gelir hesaplamalarını yapan metod
     */
    public static void gelirHesaplamalariYap() {
        System.out.println("\n--- GELİR HESAPLAMALARI ---"); // Gelir başlığı

        // Ürün fiyatları (piyasa fiyatları)
        double sutFiyati = 8.5; // Litre başına 8.5 TL
        double yumurtaFiyati = 2.0; // Adet başına 2 TL
        double yunFiyati = 180.0; // Kg başına 180 TL

        // Gelir hesaplamaları
        double sutGeliri = gunlukSutUretimi * sutFiyati; // Süt geliri
        double yumurtaGeliri = gunlukYumurtaUretimi * yumurtaFiyati; // Yumurta geliri
        double yunGeliri = gunlukYunUretimi * yunFiyati; // Yün geliri

        double toplamGelir = sutGeliri + yumurtaGeliri + yunGeliri; // Toplam gelir

        System.out.printf("Süt Geliri: %.2f TL\n", sutGeliri); // Süt geliri
        System.out.printf("Yumurta Geliri: %.2f TL\n", yumurtaGeliri); // Yumurta geliri
        System.out.printf("Yün Geliri: %.2f TL\n", yunGeliri); // Yün geliri
        System.out.println("-".repeat(25)); // Ayırıcı çizgi
        System.out.printf("Toplam Günlük Gelir: %.2f TL\n", toplamGelir); // Toplam gelir

        // Kar hesaplama
        double toplamMaliyet = gunlukYemMaliyeti + gunlukBakimMaliyeti; // Toplam maliyet
        double gunlukKar = toplamGelir - toplamMaliyet; // Günlük kar

        System.out.printf("Günlük Kar: %.2f TL\n", gunlukKar); // Günlük kar

        if (gunlukKar > 0) { // Kar edildiyse
            System.out.println("💰 Çiftlik karlı çalışıyor!"); // Karlı mesaj
        } else { // Zarar edildiyse
            System.out.println("📉 Maliyet optimizasyonu gerekli"); // Zarar mesaj
        }
    }

    /**
     * Günlük rapor oluşturan metod
     */
    public static void gunlukRaporOlustur() {
        System.out.println("\n" + "=".repeat(40)); // Rapor başlangıcı
        System.out.println("          GÜNLÜK ÇİFTLİK RAPORU"); // Rapor başlığı
        System.out.println("=".repeat(40)); // Ayırıcı çizgi

        System.out.printf("Tarih: %s\n", "2024-10-17"); // Rapor tarihi
        System.out.printf("Toplam Hayvan: %d\n", toplamHayvanSayisiniHesapla()); // Toplam hayvan
        System.out.printf("Günlük Üretim Değeri: %.2f TL\n",
                (gunlukSutUretimi * 8.5) + (gunlukYumurtaUretimi * 2.0) + (gunlukYunUretimi * 180.0)); // Üretim değeri
        System.out.printf("Günlük Maliyet: %.2f TL\n", gunlukYemMaliyeti + gunlukBakimMaliyeti); // Günlük maliyet

        System.out.println("\nÜretim Detayları:"); // Üretim detayları
        System.out.printf("- Süt: %.1f litre\n", gunlukSutUretimi); // Süt detayı
        System.out.printf("- Yumurta: %d adet\n", gunlukYumurtaUretimi); // Yumurta detayı
        System.out.printf("- Yün: %.2f kg\n", gunlukYunUretimi); // Yün detayı

        System.out.println("=".repeat(40)); // Rapor sonu
    }

    /**
     * Çiftlik önerilerini veren metod
     */
    public static void ciftlikOnerileriniVer() {
        System.out.println("\n--- ÇİFTLİK ÖNERİLERİ ---"); // Öneri başlığı

        // Verimlilik önerileri
        verimlilkOnerileriniVer(); // Verimlilik öneri metodu

        // Maliyet optimizasyon önerileri
        maliyetOptimizasyonOnerileriniVer(); // Maliyet öneri metodu

        // Yatırım önerileri
        yatirimOnerileriniVer(); // Yatırım öneri metodu
    }

    /**
     * Verimlilik önerilerini veren metod
     */
    public static void verimlilkOnerileriniVer() {
        System.out.println("📈 Verimlilik Önerileri:"); // Verimlilik başlığı

        if (gunlukSutUretimi < 400) { // Düşük süt üretimi
            System.out.println("- İnek sayısını artırarak süt üretimini artırabilirsiniz"); // Süt önerisi
        }

        if (gunlukYumurtaUretimi < 100) { // Düşük yumurta üretimi
            System.out.println("- Tavuk sayısını artırarak yumurta üretimini artırabilirsiniz"); // Yumurta önerisi
        }

        System.out.println("- Düzenli beslenme programı uygulayın"); // Beslenme önerisi
        System.out.println("- Hayvanlara düzenli egzersiz yaptırın"); // Egzersiz önerisi
    }

    /**
     * Maliyet optimizasyon önerilerini veren metod
     */
    public static void maliyetOptimizasyonOnerileriniVer() {
        System.out.println("\n💰 Maliyet Optimizasyon Önerileri:"); // Maliyet başlığı

        if (gunlukYemMaliyeti > 1000) { // Yüksek yem maliyeti
            System.out.println("- Toplu yem alımı ile maliyet düşürün"); // Yem önerisi
        }

        System.out.println("- Yerel yem tedarikçileri ile anlaşma yapın"); // Tedarikçi önerisi
        System.out.println("- Enerji tasarruflu ekipmanlar kullanın"); // Enerji önerisi
        System.out.println("- Veteriner hizmetleri için yıllık kontrat yapın"); // Veteriner önerisi
    }

    /**
     * Yatırım önerilerini veren metod
     */
    public static void yatirimOnerileriniVer() {
        System.out.println("\n🏗️ Yatırım Önerileri:"); // Yatırım başlığı

        System.out.println("- Otomatik sağım sistemi kurarak verimliliği artırın"); // Sağım önerisi
        System.out.println("- Güneş enerjisi sistemi ile elektrik maliyetini düşürün"); // Enerji önerisi
        System.out.println("- Yem depolama siloları ile yem maliyetini optimize edin"); // Depolama önerisi
        System.out.println("- Hayvan sağlık takip sistemi kurun"); // Sağlık önerisi
    }
}