package okul;

import java.util.Scanner;

public class odev1 {

    public static void main(String[] args) {

        Scanner giris = new Scanner(System.in);

        System.out.println("Personel Sayısını Giriniz:");
        int ks = giris.nextInt();

        if (ks <= 0) {
            System.out.println("Personel sayısı sıfırdan büyük olmalıdır.");
            giris.close();
            return;
        }

        String[] ad = new String[ks];
        int[] csaat = new int[ks];
        int[] msaat = new int[ks];
        int[] brutmaas = new int[ks];
        int[] netmaas = new int[ks];

        for (int i = 0; i < ks; i++) {

            System.out.println("İsmi Giriniz:");
            ad[i] = giris.next();

            System.out.println("Çalışma Saatini Giriniz:");
            csaat[i] = giris.nextInt();

            System.out.println("Mesai Saatini Giriniz:");
            msaat[i] = giris.nextInt();

            brutmaas[i] = csaat[i] * 200 + msaat[i] * 300;

            netmaas[i] = (int) (brutmaas[i] * 0.85);
        }

        do {

            Fonksiyon.menugoruntule();

            byte menu = giris.nextByte();

            switch (menu) {

            case 1:
                Fonksiyon.FonksiyonListeleme(
                        ad, csaat, msaat, brutmaas, netmaas);
                break;

            case 2:
                System.out.println("Aranacak ismi giriniz:");
                String aranacakAd = giris.next();

                Fonksiyon.Arama(
                        aranacakAd, ad, csaat, msaat,
                        brutmaas, netmaas);
                break;

            case 3:
                System.out.println("Düzeltilecek ismi giriniz:");
                String duzeltilecekAd = giris.next();

                Fonksiyon.Duzeltme(
                        duzeltilecekAd, ad, csaat, msaat,
                        brutmaas, netmaas, giris);
                break;

            case 4:
                Fonksiyon.IsimVeUcret(ad, netmaas);
                break;

            case 5:
                Fonksiyon.Ortalama(netmaas);
                break;

            case 6:
                Fonksiyon.OrtalamaUstu(ad, netmaas);
                break;

            case 7:
                System.out.println("Programdan çıkılıyor.");
                giris.close();
                return;
            default:
                System.out.println("Hatalı seçim!");
                break;
            }

        } while (true);

            }
        }
           