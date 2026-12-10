package hafta12;

public class Fonksiyon {

	public static void MenuGoruntule() {
		System.out.println("1-Listeleme\n2-İSim arama\n3-Düzeltme\n4-İsim ve Ücret,5-Ortalama");
		System.out.println("6-En düşük fatura\n7-Çıkış");
	}

	public static void Listeleme(String[] ad, int[] dk, int[] sms, int[] internet, int[] toplamOdeme,
			int[] odenecekFatura) {
		for (int i = 0; i < odenecekFatura.length; i++) {
			System.out.println("Ad : " + ad[i]);
			System.out.println("Dakika : " + dk[i]);
			System.out.println("Sms  : " + sms[i]);
			System.out.println("İnternet  : " + internet[i]);
			System.out.println("Toplam Fatura  : " + toplamOdeme[i]);
			System.out.println("Ödenecek Fatura  : " + odenecekFatura[i]);
			System.out.println("---------------------------------------");
		}

	}

	public static void Arama(String aranacakAd, String[] ad, int[] dk, int[] sms, int[] internet, int[] toplamOdeme,
			int[] odenecekFatura) {
		for (int i = 0; i < odenecekFatura.length; i++) {
			if (aranacakAd.equalsIgnoreCase(ad[i])) {
				System.out.println("Ad : " + ad[i]);
				System.out.println("Dakika : " + dk[i]);
				System.out.println("Sms  : " + sms[i]);
				System.out.println("İnternet  : " + internet[i]);
				System.out.println("Toplam Fatura  : " + toplamOdeme[i]);
				System.out.println("Ödenecek Fatura  : " + odenecekFatura[i]);
			}
		}

	}

	public static void KisaListe(String[] ad, int[] odenecekFatura) {
		for (int i = 0; i < odenecekFatura.length; i++) {
			System.out.println("Ad : " + ad[i]);
			System.out.println("Ödenecek Fatura  : " + odenecekFatura[i]);
			System.out.println("---------------------------------------");
		}
	}

	public static void Ortalama(String[] ad, int[] dk, int[] sms, int[] internet, int[] toplamOdeme,
			int[] odenecekFatura) {
		int toplam = 0;
		for (int i : odenecekFatura) {
			toplam += i;
		}
		int ort = toplam / ad.length;
		System.out.println("Ortalama Ödenecek Fatura" + ort);
		for (int i = 0; i < odenecekFatura.length; i++) {
			if (odenecekFatura[i] > ort) {
				System.out.println("Ad : " + ad[i]);
				System.out.println("Ödenecek Fatura  : " + odenecekFatura[i]);
				System.out.println("---------------------------------------");
			}
		}

	}

	public static void EnDusuk(String[] ad, int[] dk, int[] sms, int[] internet, int[] toplamOdeme,
			int[] odenecekFatura) {
		int enk = odenecekFatura[0];
		for (int i = 1; i < odenecekFatura.length; i++) {
			if (odenecekFatura[i] < enk)
				enk = odenecekFatura[i];
		}
		for (int i = 0; i < odenecekFatura.length; i++) {
			if (odenecekFatura[i] == enk) {
				System.out.println("Ad : " + ad[i]);
				System.out.println("Ödenecek Fatura  : " + odenecekFatura[i]);
				System.out.println("---------------------------------------");
			}
		}
	}

}
