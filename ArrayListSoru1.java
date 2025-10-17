package diger_sorular;

import java.util.ArrayList;
import java.util.Collections;

/**
 * SORU 9: Bir kitap kütüphanesinin kitap listesini ArrayList ile yöneten
 * ve çeşitli işlemler yapan program yazın. Kitap ekleme, çıkarma, arama,
 * sıralama ve filtreleme özelliklerini içersin.
 */
public class ArrayListSoru1 {
    public static void main(String[] args) {
        // Kitap bilgilerini tutan ArrayList - String olarak kitap adları
        ArrayList<String> kitaplar = new ArrayList<>(); // Boş liste oluşturuyoruz

        // Başlangıç kitaplarını ekliyoruz
        kitaplar.add("Suç ve Ceza"); // İlk kitap ekleme
        kitaplar.add("1984"); // İkinci kitap ekleme
        kitaplar.add("Beyaz Gece"); // Üçüncü kitap ekleme
        kitaplar.add("Simyacı"); // Dördüncü kitap ekleme
        kitaplar.add("Savaş ve Barış"); // Beşinci kitap ekleme
        kitaplar.add("Yaban"); // Altıncı kitap ekleme
        kitaplar.add("Tutunamayanlar"); // Yedinci kitap ekleme
        kitaplar.add("Kürk Mantolu Madonna"); // Sekizinci kitap ekleme

        System.out.println("=== KÜTÜPHANE KİTAP YÖNETİM SİSTEMİ ==="); // Program başlığı

        // Başlangıç durumu
        System.out.println("\nBaşlangıç Kitap Listesi:"); // Liste başlığı
        kitaplariListele(kitaplar); // Tüm kitapları listeliyoruz

        // 1. YENİ KİTAP EKLEME
        System.out.println("\n--- YENİ KİTAP EKLEME ---");
        String yeniKitap1 = "Çalıkuşu"; // Eklenecek kitap
        String yeniKitap2 = "İnce Memed"; // Eklenecek ikinci kitap

        kitaplar.add(yeniKitap1); // Liste sonuna ekliyoruz
        kitaplar.add(2, yeniKitap2); // Belirli pozisyona ekliyoruz (index 2)

        System.out.println("'" + yeniKitap1 + "' kitabı eklendi."); // Ekleme bildirimi
        System.out.println("'" + yeniKitap2 + "' kitabı 3. sıraya eklendi."); // Pozisyonlu ekleme
        kitaplariListele(kitaplar); // Güncel listeyi gösteriyoruz

        // 2. KİTAP ARAMA İŞLEMLERİ
        System.out.println("\n--- KİTAP ARAMA ---");
        String arananKitap = "1984"; // Aranacak kitap

        if (kitaplar.contains(arananKitap)) { // Kitap listede var mı kontrol
            int pozisyon = kitaplar.indexOf(arananKitap); // Kitabın pozisyonunu buluyoruz
            System.out.println("'" + arananKitap + "' kitabı kütüphanede mevcut."); // Bulundu mesajı
            System.out.println("Pozisyon: " + (pozisyon + 1) + ". sıra"); // İnsan dostu pozisyon
        } else {
            System.out.println("'" + arananKitap + "' kitabı kütüphanede bulunamadı."); // Bulunamadı mesajı
        }

        // Kısmi arama yapıyoruz
        String aramaKelimesi = "savaş"; // Arama kelimesi (küçük harf)
        System.out.println("\n'" + aramaKelimesi + "' kelimesini içeren kitaplar:");
        boolean bulundu = false; // Bulunma durumu

        for (int i = 0; i < kitaplar.size(); i++) { // Tüm kitapları kontrol ediyoruz
            String kitap = kitaplar.get(i); // İndexteki kitabı alıyoruz

            // Büyük/küçük harf duyarsız arama yapıyoruz
            if (kitap.toLowerCase().contains(aramaKelimesi.toLowerCase())) {
                System.out.println("- " + kitap + " (" + (i + 1) + ". sıra)"); // Eşleşen kitap
                bulundu = true; // Bulundu işareti
            }
        }

        if (!bulundu) { // Hiç eşleşme yoksa
            System.out.println("Arama kriterine uygun kitap bulunamadı."); // Bulunamadı mesajı
        }

        // 3. KİTAP ÇIKARMA
        System.out.println("\n--- KİTAP ÇIKARMA ---");
        String cikarilacakKitap = "Yaban"; // Çıkarılacak kitap

        if (kitaplar.remove(cikarilacakKitap)) { // Kitabı çıkarmaya çalışıyoruz
            System.out.println("'" + cikarilacakKitap + "' kitabı kütüphaneden çıkarıldı."); // Başarı mesajı
        } else {
            System.out.println("'" + cikarilacakKitap + "' kitabı bulunamadı."); // Bulunamadı mesajı
        }

        // İndex ile çıkarma
        if (!kitaplar.isEmpty()) { // Liste boş değilse
            String cikarilanKitap = kitaplar.remove(0); // İlk kitabı çıkarıyoruz
            System.out.println("İlk kitap çıkarıldı: '" + cikarilanKitap + "'"); // Çıkarma bildirimi
        }

        kitaplariListele(kitaplar); // Güncel listeyi gösteriyoruz

        // 4. LİSTE SIRALAMA
        System.out.println("\n--- ALFABETIK SIRALAMA ---");

        // Orijinal liste kopyası (değişiklik öncesi)
        ArrayList<String> orijinalSira = new ArrayList<>(kitaplar); // Kopya oluşturuyoruz

        Collections.sort(kitaplar); // Alfabetik sıralama
        System.out.println("Kitaplar alfabetik olarak sıralandı:");
        kitaplariListele(kitaplar); // Sıralı listeyi gösteriyoruz

        // Ters sıralama
        Collections.reverse(kitaplar); // Listeyi tersine çeviriyoruz
        System.out.println("\nTers alfabetik sıralama:");
        kitaplariListele(kitaplar); // Ters sıralı listeyi gösteriyoruz

        // Orijinal sıraya geri döndürme
        kitaplar.clear(); // Listeyi temizliyoruz
        kitaplar.addAll(orijinalSira); // Orijinal sırayı geri yüklüyoruz
        System.out.println("\nOrijinal sıraya döndürüldü:");
        kitaplariListele(kitaplar); // Orijinal sırayı gösteriyoruz

        // 5. LİSTE İSTATİSTİKLERİ
        System.out.println("\n--- KÜTÜPHANE İSTATİSTİKLERİ ---");
        System.out.println("Toplam Kitap Sayısı: " + kitaplar.size()); // Liste boyutu
        System.out.println("Kütüphane Kapasitesi: Sınırsız (ArrayList)"); // ArrayList özelliği

        // En uzun ve en kısa kitap isimlerini buluyoruz
        if (!kitaplar.isEmpty()) { // Liste boş değilse
            String enUzunKitap = kitaplar.get(0); // İlk kitabı en uzun olarak alıyoruz
            String enKisaKitap = kitaplar.get(0); // İlk kitabı en kısa olarak alıyoruz

            for (String kitap : kitaplar) { // Tüm kitapları kontrol ediyoruz
                if (kitap.length() > enUzunKitap.length()) { // Daha uzun kitap ismi
                    enUzunKitap = kitap; // Yeni en uzun
                }
                if (kitap.length() < enKisaKitap.length()) { // Daha kısa kitap ismi
                    enKisaKitap = kitap; // Yeni en kısa
                }
            }

            System.out.println("En Uzun İsimli Kitap: '" + enUzunKitap + "' (" +
                    enUzunKitap.length() + " karakter)"); // En uzun kitap
            System.out.println("En Kısa İsimli Kitap: '" + enKisaKitap + "' (" +
                    enKisaKitap.length() + " karakter)"); // En kısa kitap
        }

        // 6. TOPLU İŞLEMLER
        System.out.println("\n--- TOPLU İŞLEMLER ---");

        // Yeni kitaplar ekleme
        ArrayList<String> yeniKitaplar = new ArrayList<>(); // Yeni liste oluşturuyoruz
        yeniKitaplar.add("Başlangıç"); // Yeni kitap 1
        yeniKitaplar.add("Son Durak"); // Yeni kitap 2
        yeniKitaplar.add("Yolculuk"); // Yeni kitap 3

        kitaplar.addAll(yeniKitaplar); // Tüm yeni kitapları ekliyoruz
        System.out.println("3 yeni kitap toplu olarak eklendi.");
        kitaplariListele(kitaplar); // Son halini gösteriyoruz

        // Liste temizleme kontrolü
        System.out.println("\nListe temizleniyor...");
        kitaplar.clear(); // Tüm kitapları temizliyoruz
        System.out.println("Kütüphane boş mu? " + kitaplar.isEmpty()); // Boşluk kontrolü
        System.out.println("Güncel kitap sayısı: " + kitaplar.size()); // Son durum
    }

    /**
     * Kitap listesini numaralı olarak yazdıran yardımcı metod
     */
    public static void kitaplariListele(ArrayList<String> kitaplar) {
        if (kitaplar.isEmpty()) { // Liste boşsa
            System.out.println("Kütüphanede hiç kitap yok."); // Boş mesajı
            return; // Metoddan çık
        }

        System.out.println("Kitap Sayısı: " + kitaplar.size()); // Toplam sayı
        for (int i = 0; i < kitaplar.size(); i++) { // Her kitabı listele
            System.out.printf("%2d. %s\n", (i + 1), kitaplar.get(i)); // Numaralı liste
        }
    }
}