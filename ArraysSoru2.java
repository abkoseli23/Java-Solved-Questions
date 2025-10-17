package diger_sorular;

import java.util.Arrays;

/**
 * SORU 5: İki diziyi birleştirip sıralayan ve
 * ortak elemanları bulan program yazın.
 */
public class ArraysSoru2 {
    public static void main(String[] args) {
        // İki farklı dizi tanımlıyoruz
        int[] dizi1 = { 15, 23, 8, 42, 16, 4, 35 }; // İlk dizi
        int[] dizi2 = { 12, 23, 45, 8, 30, 15, 67 }; // İkinci dizi

        System.out.println("=== DİZİ BİRLEŞTİRME VE SIRALAMA ==="); // Program başlığı

        // Orijinal dizileri yazdırıyoruz
        System.out.println("Dizi 1: " + Arrays.toString(dizi1)); // İlk diziyi gösteriyoruz
        System.out.println("Dizi 2: " + Arrays.toString(dizi2)); // İkinci diziyi gösteriyoruz

        // Birleştirilmiş dizi için yeni dizi oluşturuyoruz
        int[] birlesikDizi = new int[dizi1.length + dizi2.length]; // Toplam uzunluk

        // İlk dizinin elemanlarını kopyalıyoruz
        for (int i = 0; i < dizi1.length; i++) {
            birlesikDizi[i] = dizi1[i]; // İlk diziden birleşik diziye kopyalama
        }

        // İkinci dizinin elemanlarını kopyalıyoruz
        for (int i = 0; i < dizi2.length; i++) {
            birlesikDizi[dizi1.length + i] = dizi2[i]; // İkinci diziden devam ederek kopyalama
        }

        // Birleşik diziyi yazdırıyoruz
        System.out.println("\nBirleşik Dizi (Sırasız): " + Arrays.toString(birlesikDizi));

        // Diziyi sıralıyoruz - Arrays.sort() kullanıyoruz
        Arrays.sort(birlesikDizi); // Küçükten büyüğe sıralama
        System.out.println("Birleşik Dizi (Sıralı): " + Arrays.toString(birlesikDizi));

        // Ortak elemanları buluyoruz
        System.out.println("\n--- ORTAK ELEMANLAR ---");
        boolean ortakVarMi = false; // Ortak eleman var mı kontrol değişkeni

        // İlk dizinin her elemanını kontrol ediyoruz
        for (int i = 0; i < dizi1.length; i++) {
            int eleman = dizi1[i]; // Kontrol edilecek eleman
            boolean bulunan = false; // Bu eleman daha önce işlendi mi

            // Aynı elemanın daha önce işlenip işlenmediğini kontrol ediyoruz
            for (int j = 0; j < i; j++) {
                if (dizi1[j] == eleman) { // Daha önce aynı eleman varsa
                    bulunan = true; // İşlenmiş olarak işaretle
                    break; // Döngüden çık
                }
            }

            // Eğer bu eleman daha önce işlenmediyse
            if (!bulunan) {
                // İkinci dizide bu elemanı arıyoruz
                for (int j = 0; j < dizi2.length; j++) {
                    if (dizi2[j] == eleman) { // Eleman ikinci dizide bulundu
                        System.out.println("Ortak Eleman: " + eleman); // Ortak elemanı yazdır
                        ortakVarMi = true; // Ortak eleman var
                        break; // İç döngüden çık
                    }
                }
            }
        }

        // Ortak eleman bulunamadıysa
        if (!ortakVarMi) {
            System.out.println("Hiç ortak eleman bulunamadı."); // Ortak eleman yok mesajı
        }

        // Ek istatistikler
        System.out.println("\n--- İSTATİSTİKLER ---");
        System.out.println("Dizi 1 Uzunluğu: " + dizi1.length); // İlk dizi uzunluğu
        System.out.println("Dizi 2 Uzunluğu: " + dizi2.length); // İkinci dizi uzunluğu
        System.out.println("Birleşik Dizi Uzunluğu: " + birlesikDizi.length); // Toplam uzunluk
        System.out.println("En Küçük Değer: " + birlesikDizi[0]); // Sıralı dizinin ilk elemanı
        System.out.println("En Büyük Değer: " + birlesikDizi[birlesikDizi.length - 1]); // Son eleman

        // Ortanca değeri buluyoruz
        int ortaIndex = birlesikDizi.length / 2; // Orta index
        if (birlesikDizi.length % 2 == 0) { // Çift sayıda eleman varsa
            // İki ortadaki elemanın ortalamasını alıyoruz
            double ortanca = (birlesikDizi[ortaIndex - 1] + birlesikDizi[ortaIndex]) / 2.0;
            System.out.printf("Ortanca Değer: %.1f\n", ortanca); // Ortanca yazdır
        } else { // Tek sayıda eleman varsa
            System.out.println("Ortanca Değer: " + birlesikDizi[ortaIndex]); // Ortadaki elemanı yazdır
        }
    }
}