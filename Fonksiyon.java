package nursen;

import java.util.Iterator;
import java.util.Scanner;

public class Fonksiyon {

	public static void MenuGoruntule() {
		System.out.println("1-Listele\n2-arama\n3-Düzeltme\n4-ortlamalar\n5-Borçlular\n6-Enb Maaş\n7-Çıkış");

	}

	public static void Listele(String[] ad, int[] maas, int[] kira, int[] elektrik, int[] su, int[] fatura,
			int[] eldeKalan) {
		for (int i = 0; i < eldeKalan.length; i++) {
			System.out.println("İsim : " + ad[i]);
			System.out.println("Maaş : " + maas[i]);
			System.out.println("Kira : " + kira[i]);
			System.out.println("elektrik : " + elektrik[i]);
			System.out.println("su : " + su[i]);
			System.out.println("fatura : " + fatura[i]);
			System.out.println("elde Kalan : " + eldeKalan[i]);
			System.out.println("-------------------------------");
		}
	}

	public static void Arama(String arananAd, String[] ad, int[] maas, int[] kira, int[] elektrik, int[] su,
			int[] fatura, int[] eldeKalan) {
		for (int i = 0; i < eldeKalan.length; i++) {
			if (arananAd.equalsIgnoreCase(ad[i])) {
				System.out.println("İsim : " + ad[i]);
				System.out.println("Maaş : " + maas[i]);
				System.out.println("Kira : " + kira[i]);
				System.out.println("elektrik : " + elektrik[i]);
				System.out.println("su : " + su[i]);
				System.out.println("fatura : " + fatura[i]);
				System.out.println("elde Kalan : " + eldeKalan[i]);
				System.out.println("-------------------------------");

			}
		}

	}

	public static void Duzeltme(Scanner giris, String duzeltilecekAd, String[] ad, int[] maas, int[] kira,
			int[] elektrik, int[] su, int[] fatura, int[] eldeKalan) {
		for (int i = 0; i < eldeKalan.length; i++) {
			if (duzeltilecekAd.equalsIgnoreCase(ad[i])) {
				System.out.println("İsim : " + ad[i]);
				System.out.println("Maaş : " + maas[i]);
				System.out.println("Kira : " + kira[i]);
				System.out.println("elektrik : " + elektrik[i]);
				System.out.println("su : " + su[i]);
				System.out.println("fatura : " + fatura[i]);
				System.out.println("elde Kalan : " + eldeKalan[i]);
				System.out.println("-------------------------------");
				System.out.print(i + 1 + (". yeni ismi giriniz : "));
				ad[i] = giris.next();
				System.out.println("yeni Maaş giriniz : ");
				maas[i] = giris.nextInt();
				System.out.println("yeni Kira giriniz : ");
				kira[i] = giris.nextInt();
				System.out.println("yeni Elektrik giriniz : ");
				elektrik[i] = giris.nextInt();
				System.out.println("yeni Su giriniz : ");
				su[i] = giris.nextInt();
				System.out.println("yeni Diğer faturalar toplamı giriniz : ");
				fatura[i] = giris.nextInt();
				eldeKalan[i] = maas[i] - (kira[i] + elektrik[i] + su[i] + fatura[i]);
			}
		}

	}

	public static int Ortalama(int[] sayilar) {
		int toplam = 0;
		for (int sayi : sayilar) {
			toplam += sayi;
		}
		return toplam / sayilar.length;
	}

	public static void BorcluListele(String[] ad, int[] maas, int[] kira, int[] elektrik, int[] su, int[] fatura,
			int[] eldeKalan) {
		for (int i = 0; i < eldeKalan.length; i++) {
			if(eldeKalan[i]<0) {
				System.out.println("İsim : " + ad[i]);
				System.out.println("Maaş : " + maas[i]);
				System.out.println("Kira : " + kira[i]);
				System.out.println("elektrik : " + elektrik[i]);
				System.out.println("su : " + su[i]);
				System.out.println("fatura : " + fatura[i]);
				System.out.println("elde Kalan : " + eldeKalan[i]);
				System.out.println("-------------------------------");
			}
		}
		
	}

	public static void EnbMaas(String[] ad, int[] maas, int[] kira, int[] elektrik, int[] su, int[] fatura,
			int[] eldeKalan) {
		int enb=maas[0];
		for (int i = 1; i < eldeKalan.length; i++) {
			if(maas[i]>enb) enb=maas[i];
		}
		System.out.println("En büyük maaş : "+enb);
		for (int i = 0; i < eldeKalan.length; i++) {
			if(maas[i]==enb) {
				System.out.println("İsim : " + ad[i]);
				System.out.println("Maaş : " + maas[i]);
				System.out.println("Kira : " + kira[i]);
				System.out.println("elektrik : " + elektrik[i]);
				System.out.println("su : " + su[i]);
				System.out.println("fatura : " + fatura[i]);
				System.out.println("elde Kalan : " + eldeKalan[i]);
				System.out.println("-------------------------------");
			}
		}
		
	}

}
