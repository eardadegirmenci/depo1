package eyüp;
    import java.util.Scanner;
    public class bankaUygulaması {
	

	public static void main(String[] args) {
		

		
		// Hesap Bilgileri
		double ardaBakiye = 2450;
		double enesBakiye = 1200;
		String enesIban = "TR1234567890";

		    Scanner scanner = new Scanner(System.in);

		    System.out.println("ATM'ye Hoşgeldiniz");
		    System.out.print("Kullanıcı adınız: ");
		    String kullaniciAdi = scanner.next();
		    System.out.print("Şifreniz: ");
		    String sifre = scanner.next();

		    // Giriş Kontrolü
		    if (kullaniciAdi.equals("arda12") && sifre.equals("123")) {
		        String menu = "1- Bakiye Görüntüleme\n2- Para Çekme\n3- Para Yatırma\nÇıkış için q'ya basınız";
		        System.out.println(menu);
		        System.out.print("Lütfen bir seçim yapınız: ");
		        String secim = scanner.next();

		        switch (secim) {
		            case "1":
		                System.out.println("Bakiyeniz: " + ardaBakiye);
		                break;
		            case "2":
		                System.out.print("Çekmek istediğiniz tutarı giriniz: ");
		                int cekilecekTutar = scanner.nextInt();
		                if (ardaBakiye >= cekilecekTutar) {
		                    ardaBakiye -= cekilecekTutar;
		                    System.out.println("Yeni bakiyeniz: " +ardaBakiye);
		                } else {
		                    System.out.println("Yetersiz bakiye!");
		                }
		                break;
		            case "3":
		                System.out.print("Yatırılacak tutarı giriniz: ");
		                int yatirilecekTutar = scanner.nextInt();
		                scanner.nextLine(); // Boşluk hatasını önlemek için
		                System.out.print("IBAN giriniz: ");
		                String iban = scanner.nextLine();
		                if (iban.equals(enesIban)) {
		                    ardaBakiye -= yatirilecekTutar;
		                    enesBakiye += yatirilecekTutar;
		                    System.out.println("Para Enes Bayram'a yatırıldı.");
		                }
		                break;
		        }
		    } else {
		        System.out.println("Kullanıcı adı veya şifre hatalı!");
		    }
		}
		}

	