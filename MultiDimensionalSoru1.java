package diger_sorular;

/**
 * SORU 7: Bir okulun sınıf mevcutlarını 2D dizi ile tutan ve
 * sınıf bazında, şube bazında analizler yapan program yazın.
 * 4 sınıf, her sınıfta 3 şube olsun.
 */
public class MultiDimensionalSoru1 {
    public static void main(String[] args) {
        // 2D dizi: [sınıf][şube] = öğrenci sayısı
        // 4 sınıf (9, 10, 11, 12), her sınıfta 3 şube (A, B, C)
        int[][] sinifMevcutlari = {
                { 28, 32, 25 }, // 9. sınıf şubeleri (A, B, C)
                { 30, 28, 33 }, // 10. sınıf şubeleri (A, B, C)
                { 25, 30, 27 }, // 11. sınıf şubeleri (A, B, C)
                { 22, 26, 29 } // 12. sınıf şubeleri (A, B, C)
        };

        // Sınıf ve şube isimleri
        String[] sinifIsimleri = { "9. Sınıf", "10. Sınıf", "11. Sınıf", "12. Sınıf" };
        String[] subeIsimleri = { "A", "B", "C" }; // Şube harfleri

        System.out.println("=== OKUL SINIF MEVCUTLARI ANALİZİ ==="); // Program başlığı

        // Sınıf mevcutlarını tablo halinde gösteriyoruz
        System.out.println("\nSınıf Mevcutları:"); // Tablo başlığı
        System.out.print("Sınıf      "); // Sınıf sütunu başlığı

        // Şube başlıklarını yazdırıyoruz
        for (String sube : subeIsimleri) {
            System.out.printf("%8s", sube + " Şubesi"); // Hizalı şube başlıkları
        }
        System.out.printf("%10s\n", "Toplam"); // Toplam sütunu
        System.out.println("-".repeat(50)); // Ayırıcı çizgi

        int okulToplamMevcudu = 0; // Okulun toplam öğrenci sayısı
        int[] subeToplamları = new int[3]; // Her şubenin toplam mevcudu

        // Her sınıf için işlem yapıyoruz
        for (int sinif = 0; sinif < sinifMevcutlari.length; sinif++) {
            System.out.printf("%-10s ", sinifIsimleri[sinif]); // Sınıf adı

            int sinifToplami = 0; // Bu sınıfın toplam mevcudu

            // Her şube için işlem yapıyoruz
            for (int sube = 0; sube < sinifMevcutlari[sinif].length; sube++) {
                int mevcutSayisi = sinifMevcutlari[sinif][sube]; // Şube mevcudu
                System.out.printf("%8d", mevcutSayisi); // Mevcudu yazdırıyoruz

                sinifToplami += mevcutSayisi; // Sınıf toplamına ekliyoruz
                subeToplamları[sube] += mevcutSayisi; // Şube toplamına ekliyoruz
                okulToplamMevcudu += mevcutSayisi; // Okul toplamına ekliyoruz
            }

            System.out.printf("%10d\n", sinifToplami); // Sınıf toplamını yazdırıyoruz
        }

        // Toplam satırını yazdırıyoruz
        System.out.println("-".repeat(50)); // Ayırıcı çizgi
        System.out.printf("%-10s ", "TOPLAM"); // Toplam etiketi

        for (int toplam : subeToplamları) { // Her şubenin toplamını yazdırıyoruz
            System.out.printf("%8d", toplam);
        }
        System.out.printf("%10d\n", okulToplamMevcudu); // Okul toplam mevcudu

        // İstatistik analizleri
        System.out.println("\n--- İSTATİSTİK ANALİZLERİ ---");

        // En kalabalık ve en az kalabalık sınıfları buluyoruz
        int enKalabalikSinif = 0; // En kalabalık sınıfın indexi
        int enAzKalabalikSinif = 0; // En az kalabalık sınıfın indexi
        int enYuksekMevcutSinif = 0; // En yüksek mevcutlu sınıfın toplamı
        int enDusukMevcutSinif = Integer.MAX_VALUE; // En düşük mevcutlu sınıfın toplamı

        // Her sınıfın toplam mevcudunu hesaplayıp karşılaştırıyoruz
        for (int sinif = 0; sinif < sinifMevcutlari.length; sinif++) {
            int sinifToplami = 0; // Bu sınıfın toplam mevcudu

            // Sınıfın tüm şubelerini topluyoruz
            for (int sube = 0; sube < sinifMevcutlari[sinif].length; sube++) {
                sinifToplami += sinifMevcutlari[sinif][sube];
            }

            // En kalabalık sınıf kontrolü
            if (sinifToplami > enYuksekMevcutSinif) {
                enYuksekMevcutSinif = sinifToplami; // Yeni en yüksek
                enKalabalikSinif = sinif; // En kalabalık sınıf indexi
            }

            // En az kalabalık sınıf kontrolü
            if (sinifToplami < enDusukMevcutSinif) {
                enDusukMevcutSinif = sinifToplami; // Yeni en düşük
                enAzKalabalikSinif = sinif; // En az kalabalık sınıf indexi
            }
        }

        // Sınıf analizlerini yazdırıyoruz
        System.out.printf("En Kalabalık Sınıf: %s (%d öğrenci)\n",
                sinifIsimleri[enKalabalikSinif], enYuksekMevcutSinif);
        System.out.printf("En Az Kalabalık Sınıf: %s (%d öğrenci)\n",
                sinifIsimleri[enAzKalabalikSinif], enDusukMevcutSinif);

        // Şube analizleri
        System.out.println("\n--- ŞUBE ANALİZLERİ ---");
        for (int sube = 0; sube < subeIsimleri.length; sube++) {
            double subeOrtalamasi = (double) subeToplamları[sube] / sinifIsimleri.length;
            System.out.printf("%s Şubesi Toplam: %d öğrenci (Ortalama: %.1f)\n",
                    subeIsimleri[sube], subeToplamları[sube], subeOrtalamasi);
        }

        // Genel okul istatistikleri
        System.out.println("\n--- GENEL OKUL İSTATİSTİKLERİ ---");
        System.out.println("Toplam Öğrenci Sayısı: " + okulToplamMevcudu); // Okul toplamı
        System.out.println("Toplam Sınıf Sayısı: " + sinifMevcutlari.length); // Sınıf sayısı
        System.out.println("Toplam Şube Sayısı: " + (sinifMevcutlari.length * subeIsimleri.length)); // Şube sayısı

        double okulOrtalamasi = (double) okulToplamMevcudu / (sinifMevcutlari.length * subeIsimleri.length);
        System.out.printf("Şube Başına Ortalama: %.1f öğrenci\n", okulOrtalamasi); // Şube ortalaması

        // En kalabalık ve en az kalabalık şubeyi buluyoruz
        int enKalabalikSube = sinifMevcutlari[0][0]; // İlk değeri alıyoruz
        int enAzKalabalikSube = sinifMevcutlari[0][0]; // İlk değeri alıyoruz
        String enKalabalikSubeAdi = sinifIsimleri[0] + " " + subeIsimleri[0];
        String enAzKalabalikSubeAdi = sinifIsimleri[0] + " " + subeIsimleri[0];

        // Tüm şubeleri kontrol ediyoruz
        for (int sinif = 0; sinif < sinifMevcutlari.length; sinif++) {
            for (int sube = 0; sube < sinifMevcutlari[sinif].length; sube++) {
                int mevcutSayisi = sinifMevcutlari[sinif][sube];

                if (mevcutSayisi > enKalabalikSube) { // En kalabalık şube
                    enKalabalikSube = mevcutSayisi;
                    enKalabalikSubeAdi = sinifIsimleri[sinif] + " " + subeIsimleri[sube];
                }

                if (mevcutSayisi < enAzKalabalikSube) { // En az kalabalık şube
                    enAzKalabalikSube = mevcutSayisi;
                    enAzKalabalikSubeAdi = sinifIsimleri[sinif] + " " + subeIsimleri[sube];
                }
            }
        }

        System.out.printf("En Kalabalık Şube: %s (%d öğrenci)\n", enKalabalikSubeAdi, enKalabalikSube);
        System.out.printf("En Az Kalabalık Şube: %s (%d öğrenci)\n", enAzKalabalikSubeAdi, enAzKalabalikSube);
    }
}