package diger_sorular;

/**
 * SORU 4: Bir sınıftaki öğrencilerin notlarını dizi ile tutan
 * ve istatistik hesaplayan program yazın.
 * En yüksek, en düşük, ortalama notları ve başarı yüzdesini bulun.
 */
public class ArraysSoru1 {
    public static void main(String[] args) {
        // Öğrenci notlarını içeren dizi - önceden tanımlanmış değerler
        int[] ogrenciNotlari = { 85, 72, 90, 45, 78, 92, 67, 88, 55, 73, 81, 94, 38, 76, 89 };

        System.out.println("=== SINIF NOT İSTATİSTİKLERİ ==="); // Program başlığı
        System.out.print("Öğrenci Notları: "); // Notları gösterme başlığı

        // Dizideki tüm notları yazdırıyoruz
        for (int i = 0; i < ogrenciNotlari.length; i++) {
            System.out.print(ogrenciNotlari[i]); // Her notu yazdırıyoruz
            if (i < ogrenciNotlari.length - 1) { // Son element değilse virgül ekliyoruz
                System.out.print(", ");
            }
        }
        System.out.println(); // Yeni satıra geç

        // İstatistik değişkenlerini başlatıyoruz
        int enYuksek = ogrenciNotlari[0]; // İlk elementi en yüksek olarak alıyoruz
        int enDusuk = ogrenciNotlari[0]; // İlk elementi en düşük olarak alıyoruz
        int toplam = 0; // Toplam notları sıfırlıyoruz
        int gecenSayisi = 0; // Geçen öğrenci sayısını sıfırlıyoruz

        // Dizi elemanlarını tek tek kontrol ediyoruz
        for (int not : ogrenciNotlari) { // Enhanced for loop kullanıyoruz
            toplam += not; // Toplama ekliyoruz

            if (not > enYuksek) { // Mevcut not en yüksekten büyükse
                enYuksek = not; // Yeni en yüksek not
            }

            if (not < enDusuk) { // Mevcut not en düşükten küçükse
                enDusuk = not; // Yeni en düşük not
            }

            if (not >= 60) { // Geçme notu 60 ve üzeri
                gecenSayisi++; // Geçen sayısını artırıyoruz
            }
        }

        // Ortalama hesaplıyoruz - double'a cast ediyoruz doğru sonuç için
        double ortalama = (double) toplam / ogrenciNotlari.length;

        // Başarı yüzdesini hesaplıyoruz
        double basariYuzdesi = ((double) gecenSayisi / ogrenciNotlari.length) * 100;

        // Sonuçları yazdırıyoruz
        System.out.println("\n--- İSTATİSTİK SONUÇLARI ---");
        System.out.println("Toplam Öğrenci Sayısı: " + ogrenciNotlari.length); // Dizi uzunluğu
        System.out.println("En Yüksek Not: " + enYuksek); // Maksimum değer
        System.out.println("En Düşük Not: " + enDusuk); // Minimum değer
        System.out.printf("Sınıf Ortalaması: %.2f\n", ortalama); // 2 ondalık basamak
        System.out.println("Geçen Öğrenci Sayısı: " + gecenSayisi); // Başarılı sayısı
        System.out.println("Kalan Öğrenci Sayısı: " + (ogrenciNotlari.length - gecenSayisi)); // Başarısız sayısı
        System.out.printf("Başarı Yüzdesi: %.1f%%\n", basariYuzdesi); // Yüzde hesabı

        // Not dağılımını gösteriyoruz
        System.out.println("\n--- NOT DAĞILIMI ---");
        int araliklar[][] = { { 90, 100 }, { 80, 89 }, { 70, 79 }, { 60, 69 }, { 0, 59 } }; // Not aralıkları
        String harfNotlari[] = { "AA", "BA", "BB", "CB", "FF" }; // Harf karşılıkları

        // Her aralık için sayma yapıyoruz
        for (int i = 0; i < araliklar.length; i++) {
            int sayac = 0; // Aralıktaki öğrenci sayısı

            // Dizideki her notu kontrol ediyoruz
            for (int not : ogrenciNotlari) {
                // Not belirtilen aralıkta mı kontrol ediyoruz
                if (not >= araliklar[i][0] && not <= araliklar[i][1]) {
                    sayac++; // Aralığa dahil olan sayısını artırıyoruz
                }
            }

            // Aralık bilgisini yazdırıyoruz
            System.out.printf("%s (%d-%d): %d öğrenci\n",
                    harfNotlari[i], araliklar[i][0], araliklar[i][1], sayac);
        }
    }
}