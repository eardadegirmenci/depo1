package okul;

import java.util.Scanner;

public class Fonksiyon {

    // MENÜ
    public static void menugoruntule() {

        System.out.println("\n1-Çalışan Listeleme"
                + "\n2-İsim Arama"
                + "\n3-Düzeltme"
                + "\n4-İsim ve Ücret"
                + "\n5-Ortalama"
                + "\n6-Ortalamanın Üzerinde Olanlar"
                + "\n7-Çıkış");
    }

    // CASE 1 - LİSTELEME
    public static void FonksiyonListeleme(
            String[] ad, int[] csaat, int[] msaat,
            int[] brutmaas, int[] netmaas) {

        for (int i = 0; i < ad.length; i++) {

            System.out.println("Ad: " + ad[i]);
            System.out.println("Çalışma Saati: " + csaat[i]);
            System.out.println("Mesai Saati: " + msaat[i]);
            System.out.println("Brüt Maaş: " + brutmaas[i]);
            System.out.println("Net Maaş: " + netmaas[i]);
            System.out.println("----------------------");
        }
    }

    // CASE 2 - İSİM ARAMA
    public static void Arama(
            String aranacakAd, String[] ad,
            int[] csaat, int[] msaat,
            int[] brutmaas, int[] netmaas) {

        boolean bulundu = false;

        for (int i = 0; i < ad.length; i++) {

            if (aranacakAd.equalsIgnoreCase(ad[i])) {

                bulundu = true;

                System.out.println("Ad: " + ad[i]);
                System.out.println("Çalışma Saati: " + csaat[i]);
                System.out.println("Mesai Saati: " + msaat[i]);
                System.out.println("Brüt Maaş: " + brutmaas[i]);
                System.out.println("Net Maaş: " + netmaas[i]);

                break;
            }
        }

        if (!bulundu) {
            System.out.println("Aranan kişi bulunamadı.");
        }
    }

    // CASE 3 - DÜZELTME
    public static void Duzeltme(
            String duzeltilecekAd, String[] ad,
            int[] csaat, int[] msaat,
            int[] brutmaas, int[] netmaas,
            Scanner giris) {

        boolean bulundu = false;

        for (int i = 0; i < ad.length; i++) {

            if (ad[i].equalsIgnoreCase(duzeltilecekAd)) {

                bulundu = true;

                System.out.println("Yeni Çalışma Saatini Giriniz:");
                csaat[i] = giris.nextInt();

                System.out.println("Yeni Mesai Saatini Giriniz:");
                msaat[i] = giris.nextInt();

                brutmaas[i] = csaat[i] * 200 + msaat[i] * 300;

                netmaas[i] = (int) (brutmaas[i] * 0.85);

                System.out.println("Bilgiler başarıyla düzeltildi.");

                break;
            }
        }

        
    }

    // CASE 4 - İSİM VE ÜCRET
    public static void IsimVeUcret(
            String[] ad, int[] netmaas) {

        for (int i = 0; i < ad.length; i++) {

            System.out.println("İsim: " + ad[i]);
            System.out.println("Net Maaş: " + netmaas[i]);
            System.out.println("----------------------");
        }
    }

    // CASE 5 - ORTALAMA
    public static void Ortalama(int[] netmaas) {

        int toplam = 0;

        for (int i = 0; i < netmaas.length; i++) {

            toplam += netmaas[i];
        }

        double ortalama = (double) toplam / netmaas.length;

        System.out.println("Ortalama Maaş: " + ortalama);
    }

    // CASE 6 - ORTALAMANIN ÜZERİNDE OLANLAR
    public static void OrtalamaUstu(
            String[] ad, int[] netmaas) {

        int toplam = 0;

        for (int i = 0; i < netmaas.length; i++) {

            toplam += netmaas[i];
        }

        double ortalama = (double) toplam / netmaas.length;

        System.out.println("Ortalama Maaş: " + ortalama);

        boolean bulundu = false;

        for (int i = 0; i < netmaas.length; i++) {

            if (netmaas[i] > ortalama) {

                bulundu = true;

                System.out.println("İsim: " + ad[i]);
                System.out.println("Net Maaş: " + netmaas[i]);
                System.out.println("----------------------");
            }
        }

        if (!bulundu) {
            System.out.println(
                    "Ortalamanın üzerinde maaş alan çalışan yok.");
        }
    }
}