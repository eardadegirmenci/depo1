package eyüp;

import java.util.Scanner;

public class UcakBileti {

	public static void main(String[] args) {
		Scanner giris = new Scanner(System.in);

        System.out.println("Adınızı giriniz");
        String ad = giris.next();

        System.out.println("1-Tek yön veya 2-çift yönlü uçak bileti");
        int yön = giris.nextInt();

        System.out.println("Yaşınızı Giriniz");
        int yas = giris.nextInt();

        System.out.println("Kaç km Yolculuğunuz var");
        int km = giris.nextInt();

        double normalFiyat, yasİndirimi, tipİndirimi;

        if (yas > 0 && km > 0 && (yön == 1 || yön == 2)) {

            normalFiyat = km * 0.10;

            if (yas < 12) {
                yasİndirimi = normalFiyat * 0.5;
                normalFiyat = normalFiyat - yasİndirimi;

            } else if (12 >= yas && yas <= 24) {

                yasİndirimi = normalFiyat * 0.1;

            } else if (yas >= 65) {

                yasİndirimi = normalFiyat * 0.3;

            } else {

                yasİndirimi = 0;
            }

            normalFiyat -= yasİndirimi;

            if (yön == 2) {

                tipİndirimi = normalFiyat * 0.20;
                normalFiyat = (normalFiyat - tipİndirimi) * 2;
            }

            System.out.println("Bilet Tutarınız :" + normalFiyat);

        } else {

            System.out.println("GİRDİĞİNİZ DEĞERLER YANLIŞ VEYA HATALIDIR TEKRAR DENEYİNİZ");
        }
    }
}
			

	   
		     
			 
		
			
		

	


