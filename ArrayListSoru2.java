package diger_sorular;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * SORU 10: Öğrenci not sistemi - ArrayList ile öğrenci isimlerini ve
 * notlarını tutan, ortalama hesaplayan ve başarı durumunu analiz eden program
 * yazın.
 */
public class ArrayListSoru2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Kullanıcı girişi için Scanner

        // Öğrenci bilgilerini tutacak ArrayList'ler
        ArrayList<String> ogrenciIsimleri = new ArrayList<>(); // Öğrenci isimleri
        ArrayList<Double> ogrenciNotlari = new ArrayList<>(); // Öğrenci notları

        System.out.println("=== ÖĞRENCİ NOT SİSTEMİ ==="); // Program başlığı

        // Örnek veriler ekliyoruz
        ogrenciIsimleri.add("Ahmet Yılmaz"); // İlk öğrenci
        ogrenciNotlari.add(85.5); // İlk öğrencinin notu

        ogrenciIsimleri.add("Elif Kara"); // İkinci öğrenci
        ogrenciNotlari.add(92.0); // İkinci öğrencinin notu

        ogrenciIsimleri.add("Mehmet Demir"); // Üçüncü öğrenci
        ogrenciNotlari.add(78.5); // Üçüncü öğrencinin notu

        ogrenciIsimleri.add("Zeynep Çelik"); // Dördüncü öğrenci
        ogrenciNotlari.add(45.0); // Dördüncü öğrencinin notu

        ogrenciIsimleri.add("Ali Özkan"); // Beşinci öğrenci
        ogrenciNotlari.add(67.5); // Beşinci öğrencinin notu

        boolean devamEt = true; // Program döngü kontrolü

        // Ana program döngüsü
        while (devamEt) {
            System.out.println("\n--- MENÜ ---"); // Menü başlığı
            System.out.println("1. Tüm öğrencileri listele"); // Listeleme seçeneği
            System.out.println("2. Yeni öğrenci ekle"); // Ekleme seçeneği
            System.out.println("3. Öğrenci ara"); // Arama seçeneği
            System.out.println("4. Not güncelle"); // Güncelleme seçeneği
            System.out.println("5. Öğrenci sil"); // Silme seçeneği
            System.out.println("6. Sınıf istatistikleri"); // İstatistik seçeneği
            System.out.println("7. Başarı analizi"); // Analiz seçeneği
            System.out.println("8. Çıkış"); // Çıkış seçeneği

            System.out.print("\nSeçiminizi yapın (1-8): "); // Kullanıcıdan seçim isteme
            int secim = scanner.nextInt(); // Seçimi alıyoruz
            scanner.nextLine(); // Enter karakterini temizliyoruz

            // Seçime göre işlem yapıyoruz
            switch (secim) {
                case 1: // Tüm öğrencileri listele
                    ogrencileriListele(ogrenciIsimleri, ogrenciNotlari); // Liste metodu çağrısı
                    break;

                case 2: // Yeni öğrenci ekle
                    yeniOgrenciEkle(scanner, ogrenciIsimleri, ogrenciNotlari); // Ekleme metodu
                    break;

                case 3: // Öğrenci ara
                    ogrenciAra(scanner, ogrenciIsimleri, ogrenciNotlari); // Arama metodu
                    break;

                case 4: // Not güncelle
                    notGuncelle(scanner, ogrenciIsimleri, ogrenciNotlari); // Güncelleme metodu
                    break;

                case 5: // Öğrenci sil
                    ogrenciSil(scanner, ogrenciIsimleri, ogrenciNotlari); // Silme metodu
                    break;

                case 6: // Sınıf istatistikleri
                    sinifIstatistikleri(ogrenciIsimleri, ogrenciNotlari); // İstatistik metodu
                    break;

                case 7: // Başarı analizi
                    basariAnalizi(ogrenciIsimleri, ogrenciNotlari); // Analiz metodu
                    break;

                case 8: // Çıkış
                    System.out.println("Program sonlandırılıyor..."); // Çıkış mesajı
                    devamEt = false; // Döngüyü sonlandır
                    break;

                default: // Geçersiz seçim
                    System.out.println("Geçersiz seçim! Lütfen 1-8 arası bir sayı girin."); // Hata mesajı
            }
        }

        scanner.close(); // Scanner'ı kapatıyoruz
    }

    /**
     * Tüm öğrencileri ve notlarını listeleyen metod
     */
    public static void ogrencileriListele(ArrayList<String> isimler, ArrayList<Double> notlar) {
        System.out.println("\n--- TÜM ÖĞRENCİLER ---"); // Başlık

        if (isimler.isEmpty()) { // Liste boşsa
            System.out.println("Henüz hiç öğrenci eklenmemiş."); // Boş liste mesajı
            return; // Metoddan çık
        }

        System.out.printf("%-4s %-20s %-8s %-10s\n", "No", "İsim", "Not", "Durum"); // Tablo başlığı
        System.out.println("-".repeat(45)); // Ayırıcı çizgi

        // Her öğrenciyi yazdırıyoruz
        for (int i = 0; i < isimler.size(); i++) {
            String isim = isimler.get(i); // Öğrenci ismi
            double not = notlar.get(i); // Öğrenci notu
            String durum = not >= 60 ? "GEÇTİ" : "KALDI"; // Geçme durumu

            System.out.printf("%-4d %-20s %-8.1f %-10s\n", (i + 1), isim, not, durum); // Öğrenci bilgisi
        }
    }

    /**
     * Yeni öğrenci ekleyen metod
     */
    public static void yeniOgrenciEkle(Scanner scanner, ArrayList<String> isimler, ArrayList<Double> notlar) {
        System.out.println("\n--- YENİ ÖĞRENCİ EKLEME ---"); // Başlık

        System.out.print("Öğrenci adı ve soyadı: "); // İsim isteme
        String yeniIsim = scanner.nextLine(); // İsmi alıyoruz

        System.out.print("Öğrenci notu (0-100): "); // Not isteme
        double yeniNot = scanner.nextDouble(); // Notu alıyoruz
        scanner.nextLine(); // Enter temizleme

        // Not validasyonu
        if (yeniNot < 0 || yeniNot > 100) { // Geçersiz not aralığı
            System.out.println("Hata: Not 0-100 arasında olmalıdır!"); // Hata mesajı
            return; // Metoddan çık
        }

        // Öğrenciyi ekliyoruz
        isimler.add(yeniIsim); // İsim listesine ekle
        notlar.add(yeniNot); // Not listesine ekle

        System.out.println("✓ " + yeniIsim + " başarıyla eklendi. (Not: " + yeniNot + ")"); // Başarı mesajı
    }

    /**
     * Öğrenci arayan metod
     */
    public static void ogrenciAra(Scanner scanner, ArrayList<String> isimler, ArrayList<Double> notlar) {
        System.out.println("\n--- ÖĞRENCİ ARAMA ---"); // Başlık

        if (isimler.isEmpty()) { // Liste boşsa
            System.out.println("Aranacak öğrenci yok."); // Boş liste mesajı
            return; // Metoddan çık
        }

        System.out.print("Aranacak öğrenci adı (kısmi arama yapılabilir): "); // Arama kriteri
        String aramaKelimesi = scanner.nextLine().toLowerCase(); // Arama kelimesi (küçük harf)

        boolean bulundu = false; // Bulunma durumu
        System.out.println("\nArama sonuçları:"); // Sonuç başlığı

        // Tüm öğrencilerde arama yapıyoruz
        for (int i = 0; i < isimler.size(); i++) {
            String isim = isimler.get(i); // Öğrenci ismi

            // Büyük/küçük harf duyarsız arama
            if (isim.toLowerCase().contains(aramaKelimesi)) {
                double not = notlar.get(i); // Öğrenci notu
                String durum = not >= 60 ? "GEÇTİ" : "KALDI"; // Durum

                System.out.printf("- %s (Not: %.1f, Durum: %s)\n", isim, not, durum); // Sonuç
                bulundu = true; // Bulundu işareti
            }
        }

        if (!bulundu) { // Hiç sonuç yoksa
            System.out.println("Arama kriterine uygun öğrenci bulunamadı."); // Bulunamadı mesajı
        }
    }

    /**
     * Öğrenci notu güncelleyen metod
     */
    public static void notGuncelle(Scanner scanner, ArrayList<String> isimler, ArrayList<Double> notlar) {
        System.out.println("\n--- NOT GÜNCELLEME ---"); // Başlık

        if (isimler.isEmpty()) { // Liste boşsa
            System.out.println("Güncellenecek öğrenci yok."); // Boş liste mesajı
            return; // Metoddan çık
        }

        // Öğrenci listesini gösteriyoruz
        for (int i = 0; i < isimler.size(); i++) {
            System.out.printf("%d. %s (Mevcut Not: %.1f)\n", (i + 1), isimler.get(i), notlar.get(i));
        }

        System.out.print("\nGüncellenecek öğrenci numarası: "); // Numara isteme
        int numara = scanner.nextInt(); // Numarayı alıyoruz
        scanner.nextLine(); // Enter temizleme

        // Numara validasyonu
        if (numara < 1 || numara > isimler.size()) { // Geçersiz numara
            System.out.println("Hata: Geçersiz öğrenci numarası!"); // Hata mesajı
            return; // Metoddan çık
        }

        int index = numara - 1; // Array index (0 tabanlı)
        System.out.printf("Seçilen öğrenci: %s (Mevcut Not: %.1f)\n",
                isimler.get(index), notlar.get(index)); // Seçilen öğrenci

        System.out.print("Yeni not (0-100): "); // Yeni not isteme
        double yeniNot = scanner.nextDouble(); // Yeni notu alıyoruz
        scanner.nextLine(); // Enter temizleme

        // Not validasyonu
        if (yeniNot < 0 || yeniNot > 100) { // Geçersiz not
            System.out.println("Hata: Not 0-100 arasında olmalıdır!"); // Hata mesajı
            return; // Metoddan çık
        }

        double eskiNot = notlar.get(index); // Eski notu saklıyoruz
        notlar.set(index, yeniNot); // Yeni notu set ediyoruz

        System.out.printf("✓ %s'in notu %.1f'den %.1f'e güncellendi.\n",
                isimler.get(index), eskiNot, yeniNot); // Güncelleme mesajı
    }

    /**
     * Öğrenci silen metod
     */
    public static void ogrenciSil(Scanner scanner, ArrayList<String> isimler, ArrayList<Double> notlar) {
        System.out.println("\n--- ÖĞRENCİ SİLME ---"); // Başlık

        if (isimler.isEmpty()) { // Liste boşsa
            System.out.println("Silinecek öğrenci yok."); // Boş liste mesajı
            return; // Metoddan çık
        }

        // Öğrenci listesini gösteriyoruz
        for (int i = 0; i < isimler.size(); i++) {
            System.out.printf("%d. %s (Not: %.1f)\n", (i + 1), isimler.get(i), notlar.get(i));
        }

        System.out.print("\nSilinecek öğrenci numarası: "); // Numara isteme
        int numara = scanner.nextInt(); // Numarayı alıyoruz
        scanner.nextLine(); // Enter temizleme

        // Numara validasyonu
        if (numara < 1 || numara > isimler.size()) { // Geçersiz numara
            System.out.println("Hata: Geçersiz öğrenci numarası!"); // Hata mesajı
            return; // Metoddan çık
        }

        int index = numara - 1; // Array index
        String silinenIsim = isimler.get(index); // Silinen öğrenci ismi
        double silinenNot = notlar.get(index); // Silinen öğrenci notu

        // Onay istiyoruz
        System.out.printf("'%s' adlı öğrenciyi silmek istediğinizden emin misiniz? (evet/hayır): ", silinenIsim);
        String onay = scanner.nextLine().toLowerCase(); // Onay alıyoruz

        if (onay.equals("evet") || onay.equals("e")) { // Onay verilirse
            isimler.remove(index); // İsmi siliyoruz
            notlar.remove(index); // Notu siliyoruz

            System.out.printf("✓ %s (Not: %.1f) başarıyla silindi.\n", silinenIsim, silinenNot); // Silme mesajı
        } else {
            System.out.println("Silme işlemi iptal edildi."); // İptal mesajı
        }
    }

    /**
     * Sınıf istatistiklerini gösteren metod
     */
    public static void sinifIstatistikleri(ArrayList<String> isimler, ArrayList<Double> notlar) {
        System.out.println("\n--- SINIF İSTATİSTİKLERİ ---"); // Başlık

        if (isimler.isEmpty()) { // Liste boşsa
            System.out.println("İstatistik hesaplanacak öğrenci yok."); // Boş liste mesajı
            return; // Metoddan çık
        }

        double toplam = 0; // Not toplamı
        double enYuksek = notlar.get(0); // En yüksek not
        double enDusuk = notlar.get(0); // En düşük not
        String enYuksekOgrenci = isimler.get(0); // En yüksek notlu öğrenci
        String enDusukOgrenci = isimler.get(0); // En düşük notlu öğrenci

        // Tüm notları kontrol ediyoruz
        for (int i = 0; i < notlar.size(); i++) {
            double not = notlar.get(i); // Öğrenci notu
            toplam += not; // Toplama ekliyoruz

            if (not > enYuksek) { // En yüksek not kontrolü
                enYuksek = not; // Yeni en yüksek
                enYuksekOgrenci = isimler.get(i); // En yüksek notlu öğrenci
            }

            if (not < enDusuk) { // En düşük not kontrolü
                enDusuk = not; // Yeni en düşük
                enDusukOgrenci = isimler.get(i); // En düşük notlu öğrenci
            }
        }

        double ortalama = toplam / notlar.size(); // Sınıf ortalaması

        // İstatistikleri yazdırıyoruz
        System.out.println("Toplam Öğrenci Sayısı: " + isimler.size()); // Öğrenci sayısı
        System.out.printf("Sınıf Ortalaması: %.2f\n", ortalama); // Ortalama
        System.out.printf("En Yüksek Not: %.1f (%s)\n", enYuksek, enYuksekOgrenci); // En yüksek
        System.out.printf("En Düşük Not: %.1f (%s)\n", enDusuk, enDusukOgrenci); // En düşük
        System.out.printf("Not Farkı: %.1f\n", (enYuksek - enDusuk)); // Not farkı
    }

    /**
     * Başarı analizini gösteren metod
     */
    public static void basariAnalizi(ArrayList<String> isimler, ArrayList<Double> notlar) {
        System.out.println("\n--- BAŞARI ANALİZİ ---"); // Başlık

        if (isimler.isEmpty()) { // Liste boşsa
            System.out.println("Analiz yapılacak öğrenci yok."); // Boş liste mesajı
            return; // Metoddan çık
        }

        int gecenSayisi = 0; // Geçen öğrenci sayısı
        int kalanSayisi = 0; // Kalan öğrenci sayısı

        // Geçme durumlarını sayıyoruz
        for (double not : notlar) {
            if (not >= 60) { // Geçme notu 60 ve üzeri
                gecenSayisi++; // Geçen sayısını artır
            } else {
                kalanSayisi++; // Kalan sayısını artır
            }
        }

        double basariYuzdesi = ((double) gecenSayisi / notlar.size()) * 100; // Başarı yüzdesi

        System.out.println("Geçen Öğrenci Sayısı: " + gecenSayisi); // Geçen sayısı
        System.out.println("Kalan Öğrenci Sayısı: " + kalanSayisi); // Kalan sayısı
        System.out.printf("Başarı Yüzdesi: %.1f%%\n", basariYuzdesi); // Başarı yüzdesi

        // Not aralığı dağılımı
        System.out.println("\n--- NOT DAĞILIMI ---");
        int[] araliklar = new int[5]; // AA, BA, BB, CB, FF sayıları
        String[] harfNotlari = { "AA (90-100)", "BA (80-89)", "BB (70-79)", "CB (60-69)", "FF (0-59)" };

        // Her notu aralığına göre kategorize ediyoruz
        for (double not : notlar) {
            if (not >= 90)
                araliklar[0]++; // AA
            else if (not >= 80)
                araliklar[1]++; // BA
            else if (not >= 70)
                araliklar[2]++; // BB
            else if (not >= 60)
                araliklar[3]++; // CB
            else
                araliklar[4]++; // FF
        }

        // Dağılımı yazdırıyoruz
        for (int i = 0; i < araliklar.length; i++) {
            double yuzde = ((double) araliklar[i] / notlar.size()) * 100; // Yüzde hesabı
            System.out.printf("%s: %d öğrenci (%.1f%%)\n", harfNotlari[i], araliklar[i], yuzde);
        }
    }
}