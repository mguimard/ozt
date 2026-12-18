package demo.i18n;

import java.util.Locale;
import java.util.ResourceBundle;

public class RB {

	public static void main(String[] args) {
		ResourceBundle rb = ResourceBundle
				.getBundle("demo.i18n.my-traductions",
						Locale.of("fr" , "du fin fond de la creuse"));
		System.out.println(rb.getString("hello_message"));
	}

	public static void main7(String[] args) {
		ResourceBundle rb = ResourceBundle
				.getBundle("demo.i18n.my-traductions",
						Locale.of("klingon" , "de jupiter"));
		System.out.println(rb.getString("hello_message"));
	}
	
	public static void main6(String[] args) {
		ResourceBundle rb = ResourceBundle
				.getBundle("demo.i18n.my-traductions",
						Locale.of("ESPACE"));
		System.out.println(rb.getString("hello_message"));
	}
	
	public static void main5(String[] args) {
		
		// locale : fr_FR
		// default : en US
		// 1. my-trads_fr_FR.properties
		// 2. my-trads_fr.properties
		// 3. my-trads_en_US.properties
		// 4. my-trads_en.properties
		// 5. my-trads.properties
		
		ResourceBundle rb = ResourceBundle
				.getBundle("demo.i18n.my-traductions",
						Locale.FRANCE);
		System.out.println(rb.getString("aurevoir_message"));
	}
	
	public static void main4(String[] args) {
		
		// locale : fr_FR
		// default : en US
		// 1. my-trads_fr_FR.properties
		// 2. my-trads_fr.properties
		// 3. my-trads_en_US.properties
		// 4. my-trads_en.properties
		// 5. my-trads.properties
		
		ResourceBundle rb = ResourceBundle
				.getBundle("demo.i18n.my-traductions",
						Locale.FRANCE);
		System.out.println(rb.getString("hello_message"));
	}

	public static void main3(String[] args) {
		System.out.println(Locale.getDefault()); // en_US
		ResourceBundle rb = ResourceBundle.getBundle("demo.i18n.my-traductions");
		System.out.println(rb.getString("hello_message"));
	}

	public static void main2(String[] args) {
		ResourceBundle rb = ResourceBundle.getBundle("demo.i18n.my-traductions");
		// MissingResourceException
		System.out.println(rb);
		
		String message = rb.getString("hello_message");
		System.out.println(message);
		
		System.out.println(rb.getString("vide"));
		System.out.println(rb.getString(null)); // NPE
		System.out.println(rb.getString("existe_pas"));// MissingResourceException
	} 
	
}
