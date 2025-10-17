package diger_sorular;

/**
 * SORU 8: 3x3'lük iki matrisin toplama, çıkarma ve çarpma
 * işlemlerini yapan program yazın. Matris transpozu da bulun.
 */
public class MultiDimensionalSoru2 {
    public static void main(String[] args) {
        // İlk 3x3 matris
        int[][] matris1 = {
                { 2, 4, 1 }, // İlk satır
                { 3, 7, 5 }, // İkinci satır
                { 6, 1, 8 } // Üçüncü satır
        };

        // İkinci 3x3 matris
        int[][] matris2 = {
                { 1, 3, 2 }, // İlk satır
                { 4, 2, 6 }, // İkinci satır
                { 5, 9, 3 } // Üçüncü satır
        };

        System.out.println("=== MATRİS İŞLEMLERİ ==="); // Program başlığı

        // Orijinal matrisleri yazdırıyoruz
        System.out.println("\nMATRİS 1:"); // İlk matris başlığı
        matrisYazdir(matris1); // Matris yazdırma metodu çağrısı

        System.out.println("\nMATRİS 2:"); // İkinci matris başlığı
        matrisYazdir(matris2); // Matris yazdırma metodu çağrısı

        // Matris boyutlarını alıyoruz
        int satirSayisi = matris1.length; // Satır sayısı
        int sutunSayisi = matris1[0].length; // Sütun sayısı

        // 1. MATRİS TOPLAMA İŞLEMİ
        System.out.println("\n--- MATRİS TOPLAMA (A + B) ---");
        int[][] toplamMatris = new int[satirSayisi][sutunSayisi]; // Sonuç matrisi

        // Her elemanı topluyoruz
        for (int satir = 0; satir < satirSayisi; satir++) {
            for (int sutun = 0; sutun < sutunSayisi; sutun++) {
                toplamMatris[satir][sutun] = matris1[satir][sutun] + matris2[satir][sutun];
            }
        }
        matrisYazdir(toplamMatris); // Toplam matrisini yazdırıyoruz

        // 2. MATRİS ÇIKARMA İŞLEMİ
        System.out.println("\n--- MATRİS ÇIKARMA (A - B) ---");
        int[][] farkMatris = new int[satirSayisi][sutunSayisi]; // Sonuç matrisi

        // Her elemanı çıkarıyoruz
        for (int satir = 0; satir < satirSayisi; satir++) {
            for (int sutun = 0; sutun < sutunSayisi; sutun++) {
                farkMatris[satir][sutun] = matris1[satir][sutun] - matris2[satir][sutun];
            }
        }
        matrisYazdir(farkMatris); // Fark matrisini yazdırıyoruz

        // 3. MATRİS ÇARPMA İŞLEMİ
        System.out.println("\n--- MATRİS ÇARPMA (A × B) ---");
        int[][] carpimMatris = new int[satirSayisi][sutunSayisi]; // Sonuç matrisi

        // Matris çarpımı: (i,j) elemanı = i.satır × j.sütun
        for (int i = 0; i < satirSayisi; i++) {
            for (int j = 0; j < sutunSayisi; j++) {
                carpimMatris[i][j] = 0; // Başlangıç değeri sıfır

                // İç çarpım hesabı
                for (int k = 0; k < sutunSayisi; k++) {
                    carpimMatris[i][j] += matris1[i][k] * matris2[k][j];
                }
            }
        }
        matrisYazdir(carpimMatris); // Çarpım matrisini yazdırıyoruz

        // 4. MATRİS TRANSPOZ İŞLEMLERİ
        System.out.println("\n--- MATRİS 1 TRANSPOZU (A^T) ---");
        int[][] transpozMatris1 = new int[sutunSayisi][satirSayisi]; // Transpoz matrisi

        // Transpoz: satır ve sütunları yer değiştiriyoruz
        for (int satir = 0; satir < satirSayisi; satir++) {
            for (int sutun = 0; sutun < sutunSayisi; sutun++) {
                transpozMatris1[sutun][satir] = matris1[satir][sutun]; // Koordinatları çeviriyoruz
            }
        }
        matrisYazdir(transpozMatris1); // Transpoz matrisini yazdırıyoruz

        System.out.println("\n--- MATRİS 2 TRANSPOZU (B^T) ---");
        int[][] transpozMatris2 = new int[sutunSayisi][satirSayisi]; // Transpoz matrisi

        // İkinci matrisin transpozu
        for (int satir = 0; satir < satirSayisi; satir++) {
            for (int sutun = 0; sutun < sutunSayisi; sutun++) {
                transpozMatris2[sutun][satir] = matris2[satir][sutun]; // Koordinatları çeviriyoruz
            }
        }
        matrisYazdir(transpozMatris2); // Transpoz matrisini yazdırıyoruz

        // 5. MATRİS DETERMİNANTI (3x3 için)
        System.out.println("\n--- DETERMİNANT HESAPLAMALARI ---");
        int determinant1 = matrisDeterminanti(matris1); // İlk matrisin determinantı
        int determinant2 = matrisDeterminanti(matris2); // İkinci matrisin determinantı

        System.out.println("Matris 1 Determinantı: " + determinant1); // Det(A)
        System.out.println("Matris 2 Determinantı: " + determinant2); // Det(B)

        // 6. MATRİS İZ (TRACE) HESAPLAMA
        System.out.println("\n--- MATRİS İZİ (TRACE) ---");
        int iz1 = matrisIzi(matris1); // İlk matrisin izi
        int iz2 = matrisIzi(matris2); // İkinci matrisin izi

        System.out.println("Matris 1 İzi: " + iz1); // Tr(A)
        System.out.println("Matris 2 İzi: " + iz2); // Tr(B)

        // 7. MATRİS SİMETRİ KONTROLÜ
        System.out.println("\n--- SİMETRİ KONTROLÜ ---");
        boolean simetrikMi1 = simetrikMi(matris1); // İlk matris simetrik mi
        boolean simetrikMi2 = simetrikMi(matris2); // İkinci matris simetrik mi

        System.out.println("Matris 1 Simetrik: " + (simetrikMi1 ? "Evet" : "Hayır")); // Simetri durumu
        System.out.println("Matris 2 Simetrik: " + (simetrikMi2 ? "Evet" : "Hayır")); // Simetri durumu
    }

    /**
     * Matrisin ekrana yazdırılması için yardımcı metod
     */
    public static void matrisYazdir(int[][] matris) {
        for (int satir = 0; satir < matris.length; satir++) { // Her satırı dolaşıyoruz
            System.out.print("| "); // Satır başlangıç işareti
            for (int sutun = 0; sutun < matris[satir].length; sutun++) { // Her sütunu dolaşıyoruz
                System.out.printf("%4d ", matris[satir][sutun]); // Hizalı yazdırma
            }
            System.out.println("|"); // Satır kapanış işareti
        }
    }

    /**
     * 3x3 matrisin determinantını hesaplayan metod
     */
    public static int matrisDeterminanti(int[][] matris) {
        // 3x3 determinant formülü: aei + bfg + cdh - ceg - afh - bdi
        int a = matris[0][0], b = matris[0][1], c = matris[0][2]; // İlk satır
        int d = matris[1][0], e = matris[1][1], f = matris[1][2]; // İkinci satır
        int g = matris[2][0], h = matris[2][1], i = matris[2][2]; // Üçüncü satır

        // Determinant hesaplama
        return (a * e * i) + (b * f * g) + (c * d * h) - (c * e * g) - (a * f * h) - (b * d * i);
    }

    /**
     * Matrisin izini (trace) hesaplayan metod
     * İz = ana köşegen elemanlarının toplamı
     */
    public static int matrisIzi(int[][] matris) {
        int iz = 0; // İz değerini sıfırlıyoruz
        for (int i = 0; i < matris.length; i++) { // Ana köşegen elemanları
            iz += matris[i][i]; // Köşegen elemanı ekliyoruz
        }
        return iz; // İz değerini döndürüyoruz
    }

    /**
     * Matrisin simetrik olup olmadığını kontrol eden metod
     * Simetrik matris: A = A^T (matris transpozu ile eşit)
     */
    public static boolean simetrikMi(int[][] matris) {
        for (int i = 0; i < matris.length; i++) { // Her satırı kontrol ediyoruz
            for (int j = 0; j < matris[i].length; j++) { // Her sütunu kontrol ediyoruz
                if (matris[i][j] != matris[j][i]) { // A[i][j] ≠ A[j][i] ise
                    return false; // Simetrik değil
                }
            }
        }
        return true; // Simetrik
    }
}