package demo.i18n;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesBasics {
	public static void main(String[] args) {
		
		Properties p = new Properties();
		
		try(var fis = new FileInputStream("./src/demo/i18n/my-traductions.properties")){
			p.load(fis);
		}catch (Exception e) {
			System.out.println(e.getMessage());
			return;
		}
		
		System.out.println(p);
		System.out.println(p.keySet());
		System.out.println(p.getProperty("hello_message"));
		System.out.println(p.getProperty("existe_pas"));
		System.out.println(p.getProperty("existe_pas", "valeur par défaut"));
		//System.out.println(p.getProperty(null)); // NPE
		
		var enumeration = p.keys();
		
		while(enumeration.hasMoreElements()) {
			String k = (String)enumeration.nextElement();
			System.out.println(k);			
		}
		
		p.keys().asIterator().forEachRemaining(System.out::println);
		
	}
}
