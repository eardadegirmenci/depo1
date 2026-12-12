package eyüp;

public class Fonksiyonhafta12 {
    public static void MenuGoruntule() {
	        System.out.println("1-Listeleme");
	        System.out.println("2-Isim Arama");
	        System.out.println("3-Aylık Pazar Harcama Ortalamasi");
	        System.out.println("4-Isim ve Elde Kalan Bilgisi");
	        System.out.println("5-En Yuksek Market Harcamasi Bilgileri");
	        System.out.println("6-Ortalama Maas, Pazar ve Market Harcamasi");
	        System.out.println("7-Cikis");
	    }

	    public static void Listeleme(String[] ad, int[] nm,
	            int[] hph, int[] amh) {

	        for(int i=0;i<ad.length;i++) {

	            System.out.println("Ad : "+ad[i]);
	            System.out.println("Net Maas : "+nm[i]);
	            System.out.println("Haftalik Pazar Harcamasi : "+hph[i]);
	            System.out.println("Aylik Market Harcamasi : "+amh[i]);
	            System.out.println("--------------------------");
	        }
	    }

	    public static void Arama(String aranacakAd,
	            String[] ad, int[] nm,
	            int[] hph, int[] amh) {

	        for(int i=0;i<ad.length;i++) {

	            if(aranacakAd.equalsIgnoreCase(ad[i])) {

	                System.out.println("Ad : "+ad[i]);
	                System.out.println("Net Maas : "+nm[i]);
	                System.out.println("Haftalik Pazar Harcamasi : "+hph[i]);
	                System.out.println("Aylik Market Harcamasi : "+amh[i]);
	            }
	        }
	    }

	    public static void AylikPazarOrtalamasi(int[] hph) {

	        int toplam = 0;

	        for(int i : hph) {
	            toplam += i;
	        }

	        double ortalama = (toplam * 4.0) / hph.length;

	        System.out.println("Aylik Pazar Harcamasi Ortalamasi : " + ortalama);
	    
	    }

	    public static void EldeKalan(String[] ad,
	            int[] nm, int[] hph, int[] amh) {

	        for(int i=0;i<ad.length;i++) {

	            int kalan = nm[i] - hph[i] - amh[i];

	            System.out.println("Ad : "+ad[i]);
	            System.out.println("Elde Kalan Para : "+kalan);
	        }
	    }

	    public static void EnYuksekMarket(
	            String[] ad, int[] amh) {

	        int en = amh[0];

	        for(int i=1;i<amh.length;i++) {

	            if(amh[i] > en)
	                en = amh[i];
	        }

	        for(int i=0;i<amh.length;i++) {

	            if(amh[i] == en) {

	                System.out.println("Ad : "+ad[i]);
	                System.out.println("Market Harcamasi : "+amh[i]);
	            }
	        }
	    }

	    public static void Ortalamalar(
	            int[] nm, int[] hph, int[] amh) {

	        int tm=0,tp=0,ta=0;

	        for(int i=0;i<nm.length;i++) {

	            tm += nm[i];
	            tp += hph[i];
	            ta += amh[i];
	        }

	        System.out.println("Ortalama Maas : "
	                +(tm/nm.length));

	        System.out.println("Ortalama Pazar Harcamasi : "
	                +(tp/hph.length));

	        System.out.println("Ortalama Market Harcamasi : "
	                +(ta/amh.length));
	    }
}
