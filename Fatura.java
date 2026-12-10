package hafta12;

import java.util.Scanner;

public class Fatura {
	public static void main(String[] args) {
		Scanner giris = new Scanner(System.in);
		System.out.println("Kişi sayısı giriniz : ");
		byte ks=giris.nextByte();
		String ad[]=new String[ks];
		int dk[]=new int[ks];
		int sms[]=new int[ks];
		int internet[]=new int[ks];
		int toplamOdeme[]=new int[ks];
		int odenecekFatura[]=new int[ks];
		for (int i = 0; i < ks; i++) {
			System.out.println("İsim giriniz : ");
			ad[i]=giris.next();
			System.out.println("Dakika miktarı giriniz : ");
			dk[i]=giris.nextInt();
			System.out.println("Sms miktarı giriniz : ");
			sms[i]=giris.nextInt();
			System.out.println("İnternet miktarı giriniz : ");
			internet[i]=giris.nextInt();
			toplamOdeme[i]=(int)(dk[i]*0.8+sms[i]*0.65+internet[i]*15);
			odenecekFatura[i]=(int) (toplamOdeme[i]+(toplamOdeme[i]*0.15+toplamOdeme[i]*0.004));
		}
		do {
			Fonksiyon.MenuGoruntule();
			byte menu=giris.nextByte();
			switch (menu) {
			case 1:Fonksiyon.Listeleme(ad,dk,sms,internet,toplamOdeme,odenecekFatura);break;
			case 2:System.out.println("Aranacak ismi giriniz : ");
				String aranacakAd=giris.next();
				Fonksiyon.Arama(aranacakAd,ad,dk,sms,internet,toplamOdeme,odenecekFatura);break;
			default:
				break;
			}
		}while(true);
	}
}
