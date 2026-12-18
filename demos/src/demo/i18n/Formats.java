package demo.i18n;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Currency;
import java.util.Locale;

public class Formats {

	public static void main(String[] args) {
		// Darsek DK
		// currency.properties : ZZ=DRK,999,2
		// java -Djava.util.currency.data=/path/currency.properties -jar myapp.jar
		var f = NumberFormat.getCurrencyInstance();
		f.setCurrency(Currency.getInstance("DSK"));
		System.out.println(f.format(20000));		
	}
	
	public static void main4(String[] args) {
		var f = NumberFormat.getCurrencyInstance(Locale.FRANCE);
		System.out.println(f.format(1200.8));
	}
	
	public static void main3(String[] args) throws ParseException {
		NumberFormat format = NumberFormat.getInstance(Locale.FRANCE); // default locale
		String price = format.format(1200.5f);
		System.out.println(price);
		
		Number n = format.parse("120");
		System.out.println(n);
	}
	
	public static void main2(String[] args) throws ParseException {
		NumberFormat format = NumberFormat.getInstance(); // default locale
		String price = format.format(1200.5f);
		System.out.println(price);
		
		Number n = format.parse("120");
		System.out.println(n);
	}
	
}
