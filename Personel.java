package nursen;

import java.util.Scanner;

public class Personel {

	public static void main(String[] args) {
		Scanner giris = new Scanner(System.in);
		System.out.println("Kişi sayısı giriniz:");
		byte ks = giris.nextByte();
		String ad[] = new String[ks];
		int maas[] = new int[ks];
		int kira[] = new int[ks];
		int elektrik[] = new int[ks];
		int su[] = new int[ks];
		int fatura[] = new int[ks];
		int eldeKalan[] = new int[ks];
		// veri girişleri
		for (int i = 0; i < ks; i++) {
			System.out.print(i + 1 + (". ismi giriniz : "));
			ad[i] = giris.next();
			System.out.println("Maaş giriniz : ");
			maas[i] = giris.nextInt();
			System.out.println("Kira giriniz : ");
			kira[i] = giris.nextInt();
			System.out.println("Elektrik giriniz : ");
			elektrik[i] = giris.nextInt();
			System.out.println("Su giriniz : ");
			su[i] = giris.nextInt();
			System.out.println("Diğer faturalar toplamı giriniz : ");
			fatura[i] = giris.nextInt();
			eldeKalan[i] = maas[i] - (kira[i] + elektrik[i] + su[i] + fatura[i]);
		} // veri giriş sonu
		byte menu;
		for (;;) {
			Fonksiyon.MenuGoruntule();
			menu = giris.nextByte();
			switch (menu) {
			case 1:
				Fonksiyon.Listele(ad, maas, kira, elektrik, su, fatura, eldeKalan);
				break;
			case 2:
				System.out.println("Aranacak ismi giriniz : ");
				String arananAd = giris.next();
				Fonksiyon.Arama(arananAd, ad, maas, kira, elektrik, su, fatura, eldeKalan);
				break;
			case 3:
				System.out.println("Düzeltilecek ismi giriniz : ");
				String duzeltilecekAd = giris.next();
				Fonksiyon.Duzeltme(giris, duzeltilecekAd, ad, maas, kira, elektrik, su, fatura, eldeKalan);
				break;
			case 4:
				System.out.println("Ortalama Maaş : " + Fonksiyon.Ortalama(maas));
				System.out.println("Ortalama Elde Kalan : " + Fonksiyon.Ortalama(eldeKalan));
				break;
			case 5:
				Fonksiyon.BorcluListele(ad, maas, kira, elektrik, su, fatura, eldeKalan);
				break;
			case 6:
				Fonksiyon.EnbMaas(ad, maas, kira, elektrik, su, fatura, eldeKalan);
				break;
			case 7:
				System.out.println("PRogramdan çıkılıyor...");
				System.exit(0);
				break;
			default:
				System.out.println("Yanlış menü değeri");
				break;
			}
		}
	}
}
