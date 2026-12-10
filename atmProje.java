package eyüp;

import java.util.Scanner;

public class atmProje {

	public static void main(String[] args) {
		Scanner giris = new Scanner(System.in);
		int bakiye = 1000 ,input,miktar;
		System.out.println("Merhaba Arda Banka Hoşgeldiniz ");
		System.out.println("Güncel Bakiyeniz:"+bakiye+"TL");		
		while(bakiye>0) {
		System.out.println("1-Para Yatırma");
		System.out.println("2-Para çekme");
		System.out.println("3-Bakiye Sorgulama");
		System.out.println("4-Çıkış");
		System.out.println("Yapmak İstediğiniz İşlemi Seçiniz");
		input=giris.nextInt();
		
		
		if(input==1) {
			System.out.println("yatırmak istediğiniz miktarı giriniz:");
			miktar=giris.nextInt();
			bakiye+=miktar;
		}
		else if(input==2) {
		    System.out.println("Çekmek istediğiniz tutarı giriniz:");
		    miktar = giris.nextInt();

		    if(miktar > bakiye) {
		        System.out.println("Yetersiz Bakiye");
		    } else {
		        bakiye -= miktar;
		    }
		}
		else if(input==3) {
		    System.out.println("Güncel Bakiyeniz:"+bakiye+"TL");
		
           }else if (input==4) {
 	            System.out.println("Çıkış Yapılıyor");
                break;
		   
           }else {
			System.out.println("Geçersiz İşlem!");
           }
			System.out.println("TEKRAR BEKLERİZ");
		}}}

