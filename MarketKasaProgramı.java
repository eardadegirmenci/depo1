package eyüp;

import java.util.Scanner;

public class MarketKasaProgramı {

	public static void main(String[] args) {
		Scanner giris =new Scanner(System.in);
		System.out.println("Arda Markete Hoşgeldin Nasıl Yardımcı Olabilirim");
		System.out.println("Hangi Ürünlerimizden istersiniz");
		 int secim;
	     int toplam = 0;
		do {
            System.out.println("\n=== ARDA MARKET ===");
            System.out.println("1- Süt (30 TL)");
            System.out.println("2- Ekmek (15 TL)");
            System.out.println("3- Çikolata (25 TL)");
            System.out.println("4- Cips (20 TL)");
            System.out.println("5- İçecek (18 TL)");
            System.out.println("6- Çıkış yap");
            System.out.println("0- Hesabı Öde");
            System.out.print("Seçiminiz: ");
		 secim = giris.nextInt();

            switch (secim) {
                case 0 :
            	System.out.println("Toplam Ödenecek Tutar: " + toplam + " TL");
                break;
                case 1:
                    toplam += 30;
                    System.out.println("Süt eklendi.");
                    break;
                 case 2:
                	 toplam+=15;
                	 System.out.println("Ekmek eklendi.");
                	 break;
                 case 3 :
                	 toplam+=25;
                	 System.out.println("Çikolata eklendi.");
                   break;
                 case 4 :
                	 toplam+=20;
                	 System.out.println("Cips eklendi.");
                	 break;
                 case 5 :
                	 toplam+=18;
                	 System.out.println("İçecek eklendi.");
                     break;
                 case 6 :
                	 System.out.println("ÇIKIŞ YAPILIYOR TEKRAR BEKLERİZ");
                	 break;
                 default:
                         System.out.println("Hatalı seçim!");
                         
            }            
            }while(secim!=6);
            }}
