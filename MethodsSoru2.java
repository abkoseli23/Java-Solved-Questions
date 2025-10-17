package diger_sorular;

/**
 * SORU 12: Bir e-ticaret sisteminin sipariş hesaplama metodlarını içeren
 * program yazın.
 * İndirim, vergi, kargo ücreti hesaplamaları ve müşteri kategorisine göre
 * özel fiyatlandırma yapın.
 */
public class MethodsSoru2 {
    public static void main(String[] args) {
        System.out.println("=== E-TİCARET SİPARİŞ HESAPLAMA SİSTEMİ ==="); // Program başlığı

        // Müşteri ve sipariş bilgileri
        String musteriAdi = "Ahmet Yılmaz"; // Müşteri adı
        String musteriKategorisi = "VIP"; // Müşteri kategorisi (Normal, Premium, VIP)
        double urunFiyati = 250.0; // Ürün fiyatı
        int adet = 3; // Ürün adedi
        String sehir = "İstanbul"; // Teslimat şehri
        double agirlik = 2.5; // Paket ağırlığı (kg)

        System.out.println("\n--- SİPARİŞ BİLGİLERİ ---"); // Sipariş başlığı
        System.out.println("Müşteri: " + musteriAdi); // Müşteri adı yazdırma
        System.out.println("Kategori: " + musteriKategorisi); // Kategori yazdırma
        System.out.printf("Ürün Fiyatı: %.2f TL\n", urunFiyati); // Birim fiyat
        System.out.println("Adet: " + adet); // Ürün adedi
        System.out.println("Teslimat Şehri: " + sehir); // Şehir bilgisi
        System.out.printf("Paket Ağırlığı: %.1f kg\n", agirlik); // Ağırlık bilgisi

        // Temel hesaplamalar
        double araToplamTutar = araToplamHesapla(urunFiyati, adet); // Ara toplam hesaplama
        System.out.printf("\nAra Toplam: %.2f TL\n", araToplamTutar); // Ara toplam yazdırma

        // Müşteri kategorisine göre indirim hesaplama
        double indirimOrani = musteriIndirimiHesapla(musteriKategorisi); // İndirim oranı
        double indirimTutari = indirimTutariHesapla(araToplamTutar, indirimOrani); // İndirim tutarı
        double indirimSonrasiTutar = araToplamTutar - indirimTutari; // İndirim sonrası tutar

        System.out.printf("Müşteri İndirim Oranı: %%%.0f\n", indirimOrani); // İndirim oranı yazdırma
        System.out.printf("İndirim Tutarı: %.2f TL\n", indirimTutari); // İndirim tutarı yazdırma
        System.out.printf("İndirim Sonrası Tutar: %.2f TL\n", indirimSonrasiTutar); // İndirimli tutar

        // Tutar bazlı indirim kontrolü
        double ekstraIndirimTutari = tutarBazliIndirimHesapla(indirimSonrasiTutar); // Ekstra indirim
        double ekstraIndirimSonrasi = indirimSonrasiTutar - ekstraIndirimTutari; // Ekstra indirim sonrası

        if (ekstraIndirimTutari > 0) { // Ekstra indirim varsa
            System.out.printf("Ekstra İndirim (Tutar Bazlı): %.2f TL\n", ekstraIndirimTutari); // Ekstra indirim
            System.out.printf("Toplam İndirim Sonrası: %.2f TL\n", ekstraIndirimSonrasi); // Toplam indirimi tutar
        }

        // KDV hesaplama
        double kdvOrani = 18.0; // KDV oranı %18
        double kdvTutari = kdvHesapla(ekstraIndirimSonrasi, kdvOrani); // KDV tutarı hesaplama
        double kdvDahilTutar = ekstraIndirimSonrasi + kdvTutari; // KDV dahil tutar

        System.out.printf("KDV (%%%.0f): %.2f TL\n", kdvOrani, kdvTutari); // KDV yazdırma
        System.out.printf("KDV Dahil Tutar: %.2f TL\n", kdvDahilTutar); // KDV dahil tutar

        // Kargo ücreti hesaplama
        double kargoUcreti = kargoUcretiHesapla(sehir, agirlik, musteriKategorisi); // Kargo hesaplama
        System.out.printf("Kargo Ücreti: %.2f TL\n", kargoUcreti); // Kargo ücreti yazdırma

        // Genel toplam hesaplama
        double genelToplam = genelToplamHesapla(kdvDahilTutar, kargoUcreti); // Genel toplam

        // Final hesaplama raporu
        System.out.println("\n" + "=".repeat(50)); // Ayırıcı çizgi
        System.out.println("                  FİNAL HESAPLAMA RAPORU"); // Rapor başlığı
        System.out.println("=".repeat(50)); // Ayırıcı çizgi

        siparisOzetiniYazdir(musteriAdi, musteriKategorisi, araToplamTutar,
                indirimTutari + ekstraIndirimTutari, kdvTutari,
                kargoUcreti, genelToplam); // Özet yazdırma metodu

        // Tasarruf analizi
        tasarrufAnaliziYap(urunFiyati, adet, indirimTutari,
                ekstraIndirimTutari, kargoUcreti,
                musteriKategorisi); // Tasarruf analizi

        // Kargo tahmini ve öneriler
        int kargoCekimSuresi = kargoSuresiTahmini(sehir, musteriKategorisi); // Süre tahmini
        System.out.printf("\nTahmini Kargo Süresi: %d iş günü\n", kargoCekimSuresi); // Süre yazdırma

        musteriOnerileriniGoster(musteriKategorisi, genelToplam); // Öneriler gösterme metodu
    }

    /**
     * Ara toplam hesaplayan metod
     * Birim fiyat × adet
     */
    public static double araToplamHesapla(double birimFiyat, int adet) {
        return birimFiyat * adet; // Çarpma işlemi
    }

    /**
     * Müşteri kategorisine göre indirim oranını döndüren metod
     */
    public static double musteriIndirimiHesapla(String kategori) {
        switch (kategori.toUpperCase()) { // Büyük harfe çevirip kontrol
            case "VIP": // VIP müşteriler
                return 15.0; // %15 indirim
            case "PREMIUM": // Premium müşteriler
                return 10.0; // %10 indirim
            case "NORMAL": // Normal müşteriler
                return 5.0; // %5 indirim
            default: // Belirsiz kategori
                return 0.0; // İndirim yok
        }
    }

    /**
     * İndirim tutarını hesaplayan metod
     */
    public static double indirimTutariHesapla(double tutar, double indirimOrani) {
        return tutar * (indirimOrani / 100.0); // Yüzde hesaplama
    }

    /**
     * Tutar bazlı ekstra indirim hesaplayan metod
     * 500 TL üzeri %3, 1000 TL üzeri %5 indirim
     */
    public static double tutarBazliIndirimHesapla(double tutar) {
        if (tutar >= 1000) { // 1000 TL ve üzeri
            return tutar * 0.05; // %5 indirim
        } else if (tutar >= 500) { // 500-999 TL arası
            return tutar * 0.03; // %3 indirim
        } else {
            return 0.0; // İndirim yok
        }
    }

    /**
     * KDV hesaplayan metod
     */
    public static double kdvHesapla(double tutar, double kdvOrani) {
        return tutar * (kdvOrani / 100.0); // KDV hesaplama
    }

    /**
     * Kargo ücreti hesaplayan metod
     * Şehir, ağırlık ve müşteri kategorisine göre
     */
    public static double kargoUcretiHesapla(String sehir, double agirlik, String kategori) {
        double temelUcret = 0.0; // Temel kargo ücreti

        // Şehre göre temel ücret belirleme
        switch (sehir.toLowerCase()) { // Küçük harfe çevirip kontrol
            case "istanbul":
            case "ankara":
            case "izmir":
                temelUcret = 15.0; // Büyük şehirler
                break;
            case "bursa":
            case "antalya":
            case "adana":
                temelUcret = 20.0; // Orta şehirler
                break;
            default:
                temelUcret = 25.0; // Diğer şehirler
        }

        // Ağırlığa göre ek ücret
        double agirlikUcreti = 0.0; // Ağırlık ücreti
        if (agirlik > 1.0) { // 1 kg üzeri
            agirlikUcreti = (agirlik - 1.0) * 5.0; // Her kg için 5 TL
        }

        double toplamKargo = temelUcret + agirlikUcreti; // Toplam kargo

        // Müşteri kategorisine göre kargo indirimi
        if (kategori.equalsIgnoreCase("VIP")) { // VIP müşteriler
            toplamKargo = 0.0; // Ücretsiz kargo
        } else if (kategori.equalsIgnoreCase("PREMIUM")) { // Premium müşteriler
            toplamKargo *= 0.5; // %50 indirim
        }

        return toplamKargo; // Kargo ücreti döndürme
    }

    /**
     * Genel toplam hesaplayan metod
     */
    public static double genelToplamHesapla(double kdvDahilTutar, double kargoUcreti) {
        return kdvDahilTutar + kargoUcreti; // Toplama işlemi
    }

    /**
     * Sipariş özetini yazdıran metod
     */
    public static void siparisOzetiniYazdir(String musteriAdi, String kategori, double araToplamTutar,
            double toplamIndirim, double kdvTutari, double kargoUcreti,
            double genelToplam) {
        System.out.printf("Müşteri: %s (%s)\n", musteriAdi, kategori); // Müşteri bilgisi
        System.out.printf("Ara Toplam: %.2f TL\n", araToplamTutar); // Ara toplam
        System.out.printf("Toplam İndirim: -%.2f TL\n", toplamIndirim); // Toplam indirim
        System.out.printf("KDV: %.2f TL\n", kdvTutari); // KDV tutarı
        System.out.printf("Kargo: %.2f TL\n", kargoUcreti); // Kargo ücreti
        System.out.println("-".repeat(30)); // Ayırıcı çizgi
        System.out.printf("GENEL TOPLAM: %.2f TL\n", genelToplam); // Genel toplam
    }

    /**
     * Tasarruf analizini yapan metod
     */
    public static double tasarrufAnaliziYap(double birimFiyat, int adet, double musteriIndirimi,
            double tutarIndirimi, double kargoUcreti, String kategori) {
        System.out.println("\n--- TASARRUF ANALİZİ ---"); // Analiz başlığı

        double toplamIndirim = musteriIndirimi + tutarIndirimi; // Toplam indirim

        // Normal müşterinin ödeyeceği kargo
        double normalKargo = 25.0; // Ortalama kargo ücreti
        if (kategori.equalsIgnoreCase("VIP")) { // VIP ise
            normalKargo = 25.0; // Normal kargo ücreti
        } else if (kategori.equalsIgnoreCase("PREMIUM")) { // Premium ise
            normalKargo = 25.0; // Normal kargo ücreti
        }

        double kargoTasarrufu = normalKargo - kargoUcreti; // Kargo tasarrufu
        double toplamTasarruf = toplamIndirim + kargoTasarrufu; // Toplam tasarruf

        System.out.printf("Müşteri İndirimi: %.2f TL\n", musteriIndirimi); // Müşteri indirimi
        System.out.printf("Tutar İndirimi: %.2f TL\n", tutarIndirimi); // Tutar indirimi
        System.out.printf("Kargo Tasarrufu: %.2f TL\n", kargoTasarrufu); // Kargo tasarrufu
        System.out.printf("TOPLAM TASARRUF: %.2f TL\n", toplamTasarruf); // Toplam tasarruf

        return toplamTasarruf; // Tasarruf döndürme
    }

    /**
     * Kargo süresini tahmin eden metod
     */
    public static int kargoSuresiTahmini(String sehir, String kategori) {
        int temelSure = 0; // Temel teslimat süresi

        // Şehre göre süre belirleme
        switch (sehir.toLowerCase()) { // Küçük harfe çevirip kontrol
            case "istanbul":
            case "ankara":
            case "izmir":
                temelSure = 1; // 1 iş günü
                break;
            case "bursa":
            case "antalya":
            case "adana":
                temelSure = 2; // 2 iş günü
                break;
            default:
                temelSure = 3; // 3 iş günü
        }

        // VIP müşteriler için öncelikli teslimat
        if (kategori.equalsIgnoreCase("VIP")) { // VIP müşteriler
            temelSure = Math.max(1, temelSure - 1); // En az 1 gün, 1 gün hızlı
        }

        return temelSure; // Süre döndürme
    }

    /**
     * Müşteri önerilerini gösteren metod
     */
    public static void musteriOnerileriniGoster(String kategori, double genelToplam) {
        System.out.println("\n--- MÜŞTERİ ÖNERİLERİ ---"); // Öneri başlığı

        // Kategori yükseltme önerileri
        if (kategori.equalsIgnoreCase("NORMAL")) { // Normal müşteriler için
            System.out.println("💡 Premium üyeliğe geçerek %10 indirim kazanabilirsiniz!"); // Premium önerisi
            System.out.println("💡 VIP üyeliğe geçerek %15 indirim + ücretsiz kargo avantajı!"); // VIP önerisi
        } else if (kategori.equalsIgnoreCase("PREMIUM")) { // Premium müşteriler için
            System.out.println("💡 VIP üyeliğe geçerek %15 indirim + ücretsiz kargo avantajı!"); // VIP önerisi
        }

        // Sepet tutarına göre öneriler
        if (genelToplam < 500) { // 500 TL altı
            double kalanTutar = 500 - genelToplam; // 500 TL'ye kalan
            System.out.printf("💰 %.2f TL daha alışveriş yaparak %%3 ekstra indirim kazanın!\n", kalanTutar);
        } else if (genelToplam < 1000) { // 1000 TL altı
            double kalanTutar = 1000 - genelToplam; // 1000 TL'ye kalan
            System.out.printf("💰 %.2f TL daha alışveriş yaparak %%5 ekstra indirim kazanın!\n", kalanTutar);
        }

        // Genel öneriler
        System.out.println("📦 Siparişiniz özenle hazırlanacak ve güvenli şekilde teslim edilecektir."); // Genel bilgi
        System.out.println("🔔 SMS/E-posta ile kargo takip bilgilerinizi alacaksınız."); // Takip bilgisi
    }
}