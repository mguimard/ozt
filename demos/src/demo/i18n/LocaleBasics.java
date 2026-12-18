package demo.i18n;

import java.util.Locale;

public class LocaleBasics {

	public static void main(String[] args) {
		Locale fr = Locale.FRANCE;
		Locale chinese = Locale.CHINA;
		
		String franceEnChinois = fr.getDisplayCountry(chinese);		
		System.out.println(franceEnChinois);
		
		System.out.println(fr.getCountry());
	}
	
	public static void main5(String[] args) {
		for(var locale: Locale.getAvailableLocales()) {
			System.out.println(locale);
		}
		
	}
	
	public static void main4(String[] args) {
		System.out.println(Locale.getDefault());		
		Locale.setDefault(Locale.TAIWAN);		
		System.out.println(Locale.getDefault());
	}
	
	public static void main3(String[] args) {
		Locale klingonDeLespace = Locale.of("klingon", "ESPACE");
		System.out.println(klingonDeLespace);
		System.out.println(Locale.of("", "PAYS"));
		//Locale l = Locale.of(null,null); // boom NPE
	}
	
	public static void main2(String[] args) {
		Locale francais = Locale.of("fr");
		Locale francaisDeBelgique = Locale.of("fr", "BE");
		Locale francaisDeBelgiqueProfonde = Locale.of("fr", "BE", "avec fort accent");
		System.out.println(francais);
		System.out.println(francaisDeBelgique);
		System.out.println(francaisDeBelgiqueProfonde);
	}
	
}
