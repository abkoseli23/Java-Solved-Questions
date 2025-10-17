package diger_sorular;

import java.util.Random;

/**
 * SORU 13: Rastgele sayı oyunu programı yazın. Kullanıcı 1-100 arası sayı
 * tahmin etsin.
 * Farklı zorluk seviyeleri, ipucu sistemi ve skor hesaplama metodları olsun.
 */
public class MethodCreationSoru1 {

    // Global değişkenler - tüm metodlar erişebilir
    private static int gizliSayi; // Tahmin edilecek sayı
    private static int tahminSayisi; // Yapılan tahmin sayısı
    private static int skor; // Oyuncu skoru
    private static String zorlukSeviyesi; // Seçilen zorluk seviyesi

    public static void main(String[] args) {
        System.out.println("=== SAYI TAHMİN OYUNU ==="); // Oyun başlığı

        // Oyun başlatma
        oyunuBaslat(); // Oyun başlatma metodu çağrısı

        // Ana oyun döngüsü
        boolean oyunDevam = true; // Oyun durumu kontrolü

        while (oyunDevam) { // Oyun bitene kadar devam
            int tahmin = rastgeleTahminUret(); // Otomatik tahmin üretme (demo için)
            boolean dogruTahmin = tahminKontrolEt(tahmin); // Tahmin kontrol metodu

            if (dogruTahmin) { // Doğru tahmin yapıldıysa
                oyunuBitir(); // Oyun bitiş metodu
                oyunDevam = false; // Oyunu sonlandır
            } else if (tahminSayisi >= maksimumTahminSayisiniGetir()) { // Tahmin hakkı bittiyse
                oyunuKaybettir(); // Kaybetme metodu
                oyunDevam = false; // Oyunu sonlandır
            }
        }

        // Skor tablosu gösterme
        skorTablosunuGoster(); // Skor tablosu metodu

        // Oyun istatistikleri
        oyunIstatistikleriniGoster(); // İstatistik metodu
    }

    /**
     * Oyunu başlatan ve gerekli ayarları yapan metod
     */
    public static void oyunuBaslat() {
        System.out.println("\n--- OYUN AYARLARI ---"); // Ayarlar başlığı

        // Zorluk seviyesi belirleme (rastgele demo için)
        zorlukSeviyesi = zorlukSeviyesiBelirle(); // Zorluk belirleme metodu
        System.out.println("Seçilen Zorluk: " + zorlukSeviyesi); // Zorluk yazdırma

        // Gizli sayıyı oluşturma
        gizliSayi = gizliSayiOlustur(); // Gizli sayı oluşturma metodu
        System.out.println("Gizli sayı oluşturuldu! (1-100 arası)"); // Bilgi mesajı

        // Değişkenleri sıfırlama
        tahminSayisi = 0; // Tahmin sayısını sıfırla
        skor = 1000; // Başlangıç skoru

        // Oyun kurallarını gösterme
        oyunKurallariniGoster(); // Kurallar metodu

        System.out.println("\nOyun başlıyor..."); // Başlama mesajı
    }

    /**
     * Zorluk seviyesini belirleyen metod
     */
    public static String zorlukSeviyesiBelirle() {
        Random random = new Random(); // Rastgele sayı üretici
        String[] seviyeler = { "Kolay", "Orta", "Zor" }; // Zorluk seviyeleri

        int secim = random.nextInt(seviyeler.length); // Rastgele seçim
        return seviyeler[secim]; // Seçilen seviyeyi döndür
    }

    /**
     * Gizli sayıyı oluşturan metod
     */
    public static int gizliSayiOlustur() {
        Random random = new Random(); // Rastgele sayı üretici
        return random.nextInt(100) + 1; // 1-100 arası rastgele sayı
    }

    /**
     * Oyun kurallarını gösteren metod
     */
    public static void oyunKurallariniGoster() {
        System.out.println("\n--- OYUN KURALLARI ---"); // Kurallar başlığı
        System.out.println("• 1-100 arası bir sayı tahmin edin"); // Kural 1
        System.out.println("• Maksimum tahmin hakkı: " + maksimumTahminSayisiniGetir()); // Kural 2
        System.out.println("• Her yanlış tahminde skor azalır"); // Kural 3
        System.out.println("• İpuçları ile doğru sayıya yaklaşın"); // Kural 4
    }

    /**
     * Maksimum tahmin sayısını döndüren metod
     */
    public static int maksimumTahminSayisiniGetir() {
        switch (zorlukSeviyesi) { // Zorluk seviyesine göre
            case "Kolay": // Kolay seviye
                return 15; // 15 tahmin hakkı
            case "Orta": // Orta seviye
                return 10; // 10 tahmin hakkı
            case "Zor": // Zor seviye
                return 7; // 7 tahmin hakkı
            default: // Varsayılan
                return 10; // 10 tahmin hakkı
        }
    }

    /**
     * Rastgele tahmin üreten metod (demo amaçlı)
     */
    public static int rastgeleTahminUret() {
        Random random = new Random(); // Rastgele sayı üretici
        int tahmin = random.nextInt(100) + 1; // 1-100 arası tahmin

        tahminSayisi++; // Tahmin sayısını artır
        System.out.printf("\n%d. Tahmin: %d\n", tahminSayisi, tahmin); // Tahmin yazdırma

        return tahmin; // Tahmini döndür
    }

    /**
     * Tahmin kontrolü yapan metod
     */
    public static boolean tahminKontrolEt(int tahmin) {
        if (tahmin == gizliSayi) { // Doğru tahmin
            System.out.println("🎉 TEBRİKLER! Doğru tahmin!"); // Başarı mesajı
            return true; // Doğru tahmin döndür
        } else {
            // Yanlış tahmin - ipucu ver
            ipucuVer(tahmin); // İpucu metodu çağrısı
            skorAzalt(); // Skor azaltma metodu

            // Kalan tahmin hakkını göster
            int kalanHak = maksimumTahminSayisiniGetir() - tahminSayisi; // Kalan hak hesaplama
            if (kalanHak > 0) { // Hak varsa
                System.out.printf("Kalan tahmin hakkı: %d\n", kalanHak); // Kalan hak gösterme
            }

            return false; // Yanlış tahmin döndür
        }
    }

    /**
     * İpucu veren metod
     */
    public static void ipucuVer(int tahmin) {
        int fark = Math.abs(gizliSayi - tahmin); // Fark hesaplama

        // Yakınlık kontrolü
        if (fark <= 5) { // Çok yakın
            System.out.println("🔥 ÇOK YAKIN! Neredeyse buldunuz!"); // Çok yakın mesajı
        } else if (fark <= 15) { // Yakın
            System.out.println("🔶 YAKIN! Doğru yöndesiniz!"); // Yakın mesajı
        } else if (fark <= 30) { // Uzak
            System.out.println("🔹 UZAK! Biraz daha odaklanın!"); // Uzak mesajı
        } else { // Çok uzak
            System.out.println("❄️ ÇOK UZAK! Tamamen farklı bir bölge deneyin!"); // Çok uzak mesajı
        }

        // Büyük/küçük ipucu
        if (tahmin < gizliSayi) { // Tahmin küçük
            System.out.println("⬆️ Daha BÜYÜK bir sayı deneyin!"); // Büyük ipucu
        } else { // Tahmin büyük
            System.out.println("⬇️ Daha KÜÇÜK bir sayı deneyin!"); // Küçük ipucu
        }

        // Özel ipuçları
        ozelIpucuVer(); // Özel ipucu metodu
    }

    /**
     * Özel ipuçları veren metod
     */
    public static void ozelIpucuVer() {
        if (tahminSayisi == 3) { // 3. tahminde
            if (gizliSayi % 2 == 0) { // Çift sayı ise
                System.out.println("💡 İpucu: Gizli sayı ÇİFT bir sayıdır!"); // Çift ipucu
            } else { // Tek sayı ise
                System.out.println("💡 İpucu: Gizli sayı TEK bir sayıdır!"); // Tek ipucu
            }
        } else if (tahminSayisi == 5) { // 5. tahminde
            if (gizliSayi <= 50) { // 50'den küçük
                System.out.println("💡 İpucu: Gizli sayı 50'den KÜÇÜK veya EŞİT!"); // Küçük ipucu
            } else { // 50'den büyük
                System.out.println("💡 İpucu: Gizli sayı 50'den BÜYÜK!"); // Büyük ipucu
            }
        } else if (tahminSayisi == 7) { // 7. tahminde
            int onlarBasamagi = gizliSayi / 10; // Onlar basamağı
            System.out.printf("💡 İpucu: Gizli sayının onlar basamağı %d!\n", onlarBasamagi); // Onlar ipucu
        }
    }

    /**
     * Skor azaltan metod
     */
    public static void skorAzalt() {
        int azaltilacakSkor = skorAzaltmaMiktariniHesapla(); // Azaltma miktarı hesaplama
        skor -= azaltilacakSkor; // Skordan azalt

        if (skor < 0) { // Skor negatif olmasın
            skor = 0; // Sıfıra eşitle
        }

        System.out.printf("Skor: %d (-%d)\n", skor, azaltilacakSkor); // Skor gösterme
    }

    /**
     * Skor azaltma miktarını hesaplayan metod
     */
    public static int skorAzaltmaMiktariniHesapla() {
        switch (zorlukSeviyesi) { // Zorluk seviyesine göre
            case "Kolay": // Kolay seviye
                return 50; // 50 puan azalt
            case "Orta": // Orta seviye
                return 75; // 75 puan azalt
            case "Zor": // Zor seviye
                return 100; // 100 puan azalt
            default: // Varsayılan
                return 75; // 75 puan azalt
        }
    }

    /**
     * Oyunu bitiren metod (kazanma durumu)
     */
    public static void oyunuBitir() {
        System.out.println("\n" + "🎊".repeat(20)); // Kutlama
        System.out.println("        OYUNU KAZANDINIZ!"); // Kazanma mesajı
        System.out.println("🎊".repeat(20)); // Kutlama

        // Oyun sonucu bilgileri
        System.out.printf("Gizli Sayı: %d\n", gizliSayi); // Gizli sayı açıklama
        System.out.printf("Tahmin Sayısı: %d\n", tahminSayisi); // Yapılan tahmin sayısı
        System.out.printf("Final Skoru: %d\n", skor); // Final skoru
        System.out.printf("Zorluk Seviyesi: %s\n", zorlukSeviyesi); // Zorluk seviyesi

        // Bonus skor hesaplama
        int bonusSkor = bonusSkorHesapla(); // Bonus skor metodu
        if (bonusSkor > 0) { // Bonus varsa
            skor += bonusSkor; // Skora ekle
            System.out.printf("Bonus Skor: +%d\n", bonusSkor); // Bonus gösterme
            System.out.printf("Toplam Skor: %d\n", skor); // Toplam skor
        }

        // Performans değerlendirmesi
        performansDegerlendirmesiYap(); // Performans metodu
    }

    /**
     * Bonus skor hesaplayan metod
     */
    public static int bonusSkorHesapla() {
        int maksimumTahmin = maksimumTahminSayisiniGetir(); // Maksimum tahmin sayısı
        int kalanTahmin = maksimumTahmin - tahminSayisi; // Kalan tahmin sayısı

        return kalanTahmin * 50; // Her kalan tahmin için 50 bonus
    }

    /**
     * Performans değerlendirmesi yapan metod
     */
    public static void performansDegerlendirmesiYap() {
        System.out.println("\n--- PERFORMANS DEĞERLENDİRMESİ ---"); // Değerlendirme başlığı

        int maksimumTahmin = maksimumTahminSayisiniGetir(); // Maksimum tahmin
        double basariOrani = ((double) (maksimumTahmin - tahminSayisi) / maksimumTahmin) * 100; // Başarı oranı

        System.out.printf("Başarı Oranı: %.1f%%\n", basariOrani); // Başarı oranı gösterme

        // Seviye belirleme
        String seviye = ""; // Performans seviyesi
        if (basariOrani >= 80) { // %80 ve üzeri
            seviye = "MÜKEMMEL 🏆"; // Mükemmel seviye
        } else if (basariOrani >= 60) { // %60-79 arası
            seviye = "ÇOK İYİ 🥈"; // Çok iyi seviye
        } else if (basariOrani >= 40) { // %40-59 arası
            seviye = "İYİ 🥉"; // İyi seviye
        } else if (basariOrani >= 20) { // %20-39 arası
            seviye = "ORTA 📝"; // Orta seviye
        } else { // %20'nin altı
            seviye = "GELİŞTİRİLEBİLİR 📚"; // Geliştirilebilir seviye
        }

        System.out.printf("Performans Seviyesi: %s\n", seviye); // Seviye gösterme
    }

    /**
     * Oyunu kaybettiren metod
     */
    public static void oyunuKaybettir() {
        System.out.println("\n" + "💔".repeat(15)); // Üzgün emoji
        System.out.println("      OYUNU KAYBETTİNİZ!"); // Kaybetme mesajı
        System.out.println("💔".repeat(15)); // Üzgün emoji

        System.out.printf("Gizli Sayı: %d\n", gizliSayi); // Gizli sayıyı açıklama
        System.out.printf("Toplam Tahmin: %d\n", tahminSayisi); // Yapılan tahmin sayısı
        System.out.printf("Final Skoru: %d\n", skor); // Final skoru

        // Motivasyon mesajı
        System.out.println("\n🌟 Vazgeçmeyin! Bir sonraki oyunda daha başarılı olacaksınız!"); // Motivasyon
    }

    /**
     * Skor tablosunu gösteren metod
     */
    public static void skorTablosunuGoster() {
        System.out.println("\n--- SKOR TABLOSU ---"); // Skor tablosu başlığı

        // Sahte skor tablosu (demo için)
        String[] oyuncular = { "Ali", "Ayşe", "Mehmet", "Fatma", "Ahmet" }; // Oyuncu isimleri
        int[] skorlar = { 1250, 1100, 950, 800, 650 }; // Skorlar

        System.out.printf("%-3s %-10s %-8s\n", "Sıra", "Oyuncu", "Skor"); // Tablo başlığı
        System.out.println("-".repeat(25)); // Ayırıcı çizgi

        // Mevcut oyuncu skorunu uygun yere yerleştirme
        boolean skorEklendi = false; // Skor eklenip eklenmediği kontrolü
        int siralama = 1; // Sıralama sayacı

        for (int i = 0; i < skorlar.length; i++) { // Her skor için
            if (!skorEklendi && skor > skorlar[i]) { // Mevcut skor daha yüksekse
                System.out.printf("%-3d %-10s %-8d 👑\n", siralama, "SİZ", skor); // Mevcut oyuncu
                skorEklendi = true; // Skor eklendi işareti
                siralama++; // Sıralama artır
            }

            System.out.printf("%-3d %-10s %-8d\n", siralama, oyuncular[i], skorlar[i]); // Diğer oyuncular
            siralama++; // Sıralama artır
        }

        // Eğer skor en altta ise
        if (!skorEklendi) { // Skor henüz eklenmemişse
            System.out.printf("%-3d %-10s %-8d 👑\n", siralama, "SİZ", skor); // En altta ekle
        }
    }

    /**
     * Oyun istatistiklerini gösteren metod
     */
    public static void oyunIstatistikleriniGoster() {
        System.out.println("\n--- OYUN İSTATİSTİKLERİ ---"); // İstatistik başlığı

        System.out.printf("Zorluk Seviyesi: %s\n", zorlukSeviyesi); // Zorluk seviyesi
        System.out.printf("Toplam Tahmin: %d\n", tahminSayisi); // Toplam tahmin
        System.out.printf("Maksimum Tahmin: %d\n", maksimumTahminSayisiniGetir()); // Maksimum tahmin
        System.out.printf("Kullanılan Hak: %.1f%%\n", ((double) tahminSayisi / maksimumTahminSayisiniGetir()) * 100); // Kullanılan
                                                                                                                      // hak
                                                                                                                      // yüzdesi
        System.out.printf("Final Skor: %d\n", skor); // Final skor

        // Gizli sayı analizi
        System.out.println("\n--- GİZLİ SAYI ANALİZİ ---"); // Analiz başlığı
        System.out.printf("Gizli Sayı: %d\n", gizliSayi); // Gizli sayı
        System.out.printf("Çift/Tek: %s\n", (gizliSayi % 2 == 0) ? "Çift" : "Tek"); // Çift/tek bilgisi
        System.out.printf("Onlar Basamağı: %d\n", gizliSayi / 10); // Onlar basamağı
        System.out.printf("Birler Basamağı: %d\n", gizliSayi % 10); // Birler basamağı
        System.out.printf("Rakamlar Toplamı: %d\n", (gizliSayi / 10) + (gizliSayi % 10)); // Rakamlar toplamı
    }
}