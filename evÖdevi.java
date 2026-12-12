package eyüp;

import java.util.Scanner;
public class evÖdevi {

	public static void main(String[] args) {
		Scanner giris = new Scanner(System.in);
		System.out.println("Kişi Sayısını Giriniz ");
		byte ks=giris.nextByte();
		String ad[]=new String[ks];
		int[] nm= new int[ks];
		int[] hph=new int[ks];
		int[] amh=new int[ks];
		for (int i = 0; i < ks; i++) {
			System.out.println("İsim giriniz : ");
			ad[i]=giris.next();
			System.out.println("Net Maaşı Giriniz : ");
			nm[i]=giris.nextInt();
			System.out.println("Haftalık Pazar Harcamasını Giriniz:");
			hph[i]=giris.nextInt();
			System.out.println("Aylık Market Harcaması : ");
			amh[i]=giris.nextInt();
			}
do {
	Fonksiyonhafta12.MenuGoruntule();
	byte menu=giris.nextByte();
	switch (menu) {
	case 1:Fonksiyonhafta12.Listeleme(ad,nm,hph,amh);break;
	case 2:System.out.println("Aranacak ismi giriniz : ");
	String aranacakAd=giris.next();
	Fonksiyonhafta12.Arama(aranacakAd,ad,nm,hph,amh);break;
	case 3:
	    Fonksiyonhafta12.AylikPazarOrtalamasi(hph);
	    break;
	case 4:
	    Fonksiyonhafta12.EldeKalan(ad,nm,hph,amh);
	    break;

	case 5:
	    Fonksiyonhafta12.EnYuksekMarket(ad,amh);
	    break;

	case 6:
	    Fonksiyonhafta12.Ortalamalar(nm,hph,amh);
	    break;

	case 7:
	    System.out.println("Program Sonlandi");
	    System.exit(0);
	    break;

	default:
	    System.out.println("Hatali Secim");

	break;
}
}while(true);
}
}