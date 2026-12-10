package hafta10;

import java.util.Scanner;

public class Ogrenci1 {

	public static void main(String[] args) {
		Scanner giris = new Scanner(System.in);
		System.out.println("Kişi sayısı girin  :");
		byte ks = giris.nextByte();
		String adlar[] = new String[ks];
		byte vn[] = new byte[ks];
		byte fn[] = new byte[ks];
		byte bn[] = new byte[ks];
		for (int i = 0; i < ks; i++) {
			System.out.println(i + 1 + ". kişinin adı :");
			adlar[i] = giris.next();
			System.out.println("Vize Notu gir: ");
			vn[i] = giris.nextByte();
			System.out.println("Final Notu gir: ");
			fn[i] = giris.nextByte();
			bn[i] = (byte) ((vn[i] + fn[i]) / 2);
		}
		byte menu;
		for (;;) {
			MenuGoruntule();
			menu = giris.nextByte();
			switch (menu) {
			case 0:
				System.out.println("Bitti");
				System.exit(0);
				break;
			case 1:
				for (int i = 0; i < ks; i++) {
					System.out.println("İsim : " + adlar[i]);
					System.out.println("Vize Notu : " + vn[i]);
					System.out.println("Final notu : " + fn[i]);
					System.out.println("Başarı notu : " + bn[i]);
					System.out.println("-----------------");
				}
				break;
			case 2:
				System.out.println("Aranacak adı giriniz : ");
				String aranaAd = giris.next();
				for (int i = 0; i < ks; i++) {
					if (adlar[i].equalsIgnoreCase(aranaAd)) {
						System.out.println("İsim : " + adlar[i]);
						System.out.println("Vize Notu : " + vn[i]);
						System.out.println("Final notu : " + fn[i]);
						System.out.println("Başarı notu : " + bn[i]);
						System.out.println("-----------------");
					}
				}
				break;
			case 3:
				byte vnOrt = Ortalama(vn);
				System.out.println("Vize Not ortalaması  : " + vnOrt);
				byte fnOrt = Ortalama(fn);
				System.out.println("Final Not ortalaması  : " + fnOrt);
				byte bnOrt = Ortalama(bn);
				System.out.println("Başarı Not ortalaması  : " + bnOrt);
				break;
			case 4:
				byte bnOrt1 = Ortalama(bn);
				for (int i = 0; i < ks; i++) {
					if (bn[i] > bnOrt1) {
						System.out.println("İsim : " + adlar[i]);
						System.out.println("Vize Notu : " + vn[i]);
						System.out.println("Final notu : " + fn[i]);
						System.out.println("Başarı notu : " + bn[i]);
						System.out.println("-----------------");
					}
				}

				break;
			case 5:
				byte enb = bn[0];
				for (int i = 1; i < ks; i++) {
					if (bn[i] > enb)
						enb = bn[i];
				}
				System.out.println("En büyük başarım Notu : " + enb);
				for (int i = 0; i < ks; i++) {
					if (bn[i] == enb) {
						System.out.println("İsim : " + adlar[i]);
						System.out.println("Vize Notu : " + vn[i]);
						System.out.println("Final notu : " + fn[i]);
						System.out.println("Başarı notu : " + bn[i]);
						System.out.println("-----------------");
					}
				}
				break;

			default:
				System.out.println("Yanlış Menü değeri");
				break;
			}
		}
	}

	private static byte Ortalama(byte[] sinavNotu) {
		int toplam = 0;
		for (byte sinav : sinavNotu) {
			toplam += sinav;
		}
		return (byte) (toplam / sinavNotu.length);
	}

	private static void MenuGoruntule() {
		System.out.println("0-Çıkış\n1-Listeleme\n2-İsim arama\n3-Ortalamalar");
		System.out.println("4-Ortalamadan buyuk\n5-En büyük başarı");
	}

}
