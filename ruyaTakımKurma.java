package degirmenci;

import java.util.Scanner;

public class ruyaTakımKurma {

    public static void main(String[] args) {

        Scanner giris = new Scanner(System.in);

        String[] kaleci = new String[1];
        String[] defans = new String[4];
        String[] ortasaha = new String[3];
        String[] kanat = new String[2];
        String[] forvet = new String[1];

        int kaleciSayisi = 0;
        int defansSayisi = 0;
        int ortaSayisi = 0;
        int kanatSayisi = 0;
        int forvetSayisi = 0;

        int role = 0;

        System.out.println("----- BIR RUYA TAKIMI KURUNUZ -----");

        do {

            System.out.println("\nBir mevki seciniz:");
            System.out.println("1-Kaleci");
            System.out.println("2-Defans");
            System.out.println("3-Orta Saha");
            System.out.println("4-Kanat");
            System.out.println("5-Forvet");
            System.out.println("6-Takimi Goster");
            System.out.println("0-Cikis");

            System.out.print("Seciminiz: ");

            if (!giris.hasNextInt()) { //Girilen değer tam sayı mı diye kontrol eder.
                System.out.println("Lutfen sayi giriniz!");
                giris.nextLine();
                continue;
            }

            role = giris.nextInt(); 
            giris.nextLine();        

            switch (role) {

                case 1: {

                    if (kaleciSayisi < 1) {

                        System.out.println("Buffon, Casillas, Muslera, Courtois, Neuer");

                        System.out.print("Kalecinizi seciniz: ");
                        kaleci[kaleciSayisi] = giris.nextLine();

                        kaleciSayisi++;

                        System.out.println("Kaleci takima eklendi.");

                    } else {
                        System.out.println("Kaleci kontenjani dolu!");
                    }

                    break;
                }

                case 2: {

                    if (defansSayisi < 4) {

                        System.out.println("Van Dijk, Ramos, Puyol, Vida, Beckenbauer");

                        System.out.print("Defans oyuncunuzu seciniz: ");
                        defans[defansSayisi] = giris.nextLine();

                        defansSayisi++;

                        System.out.println("Defans oyuncusu takima eklendi.");

                    } else {
                        System.out.println("Defans kontenjani dolu!");
                    }

                    break;
                }

                case 3: {

                    if (ortaSayisi < 3) {

                        System.out.println("Xavi, Iniesta, Toni Kroos, Modric, Gattuso, Arda Guler");

                        System.out.print("Orta saha oyuncunuzu seciniz: ");
                        ortasaha[ortaSayisi] = giris.nextLine();

                        ortaSayisi++;

                        System.out.println("Orta saha oyuncusu takima eklendi.");

                    } else {
                        System.out.println("Orta saha kontenjani dolu!");
                    }

                    break;
                }

                case 4: {

                    if (kanatSayisi < 2) {

                        System.out.println("Messi, Ronaldo, Neymar, Salah, Vinicius");

                        System.out.print("Kanat oyuncunuzu seciniz: ");
                        kanat[kanatSayisi] = giris.nextLine();

                        kanatSayisi++;

                        System.out.println("Kanat oyuncusu takima eklendi.");

                    } else {
                        System.out.println("Kanat kontenjani dolu!");
                    }

                    break;
                }

                case 5: {

                    if (forvetSayisi < 1) {

                        System.out.println("Haaland, Mbappe, Lewandowski, Benzema, Ibrahimovic");

                        System.out.print("Forvetinizi seciniz: ");
                        forvet[forvetSayisi] = giris.nextLine();

                        forvetSayisi++;

                        System.out.println("Forvet takima eklendi.");

                    } else {
                        System.out.println("Forvet kontenjani dolu!");
                    }

                    break;
                }

                case 6: {

                    System.out.println("\n========== RUYA TAKIMINIZ ==========");

                    System.out.println("\n---------- FORVET ----------");

                    for (int i = 0; i < forvetSayisi; i++) {
                        System.out.println(forvet[i]);
                    }

                    System.out.println("\n---------- KANATLAR ----------");

                    for (int i = 0; i < kanatSayisi; i++) {
                        System.out.println(kanat[i]);
                    }

                    System.out.println("\n---------- ORTA SAHA ----------");

                    for (int i = 0; i < ortaSayisi; i++) {
                        System.out.println(ortasaha[i]);
                    }

                    System.out.println("\n---------- DEFANS ----------");

                    for (int i = 0; i < defansSayisi; i++) {
                        System.out.println(defans[i]);
                    }

                    System.out.println("\n---------- KALECI ----------");

                    for (int i = 0; i < kaleciSayisi; i++) {
                        System.out.println(kaleci[i]);
                    }

                    int toplam = kaleciSayisi + defansSayisi
                            + ortaSayisi + kanatSayisi + forvetSayisi;

                    System.out.println("\nToplam oyuncu: " + toplam + "/11");

                    if (toplam == 11) {
                        System.out.println("Tebrikler! Takiminiz tamamlandi.");
                    } else {
                        System.out.println("Takiminiz henuz tamamlanmadi.");
                    }

                    break;
                }

                case 0: {
                    System.out.println("Program kapatiliyor.");
                    break;
                }

                default: {
                    System.out.println("Hatali secim yaptiniz!");
                    break;
                }
            }

        } while (role != 0);

        
    }
}


