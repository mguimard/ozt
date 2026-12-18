package demo.i18n;

import java.io.IOException;
import java.net.URL;
import java.util.Enumeration;
import java.util.ListResourceBundle;
import java.util.Locale;
import java.util.ResourceBundle;

class MyTrad extends ListResourceBundle {
	public MyTrad() {}
	
	@Override
	protected Object[][] getContents() {
		// base de données
		// http
		// etc.
		Object[][] data = {
			{"hello_message" , "bonjour depuis du code source"}
		};
		
		return data;
	}
}

class MyTrad_klingon extends ListResourceBundle {
	public MyTrad_klingon() {}
	
	@Override
	protected Object[][] getContents() {
		// base de données
		// http
		// etc.
		Object[][] data = {
			{"hello_message" , "iolazejzohef"}
		};
		
		return data;
	}
}

public class DynamicRB {
	
	public static void main(String[] args) throws IOException {
		ClassLoader classLoader = Thread.currentThread()
                .getContextClassLoader();
		
		Enumeration<URL> resources =
			    classLoader.getResources("");
		
		resources.asIterator().forEachRemaining(System.out::println);
		
	}
	
	public static void main3(String[] args) {		
		ResourceBundle rb = ResourceBundle.getBundle("demo.i18n.MyTrad",
				Locale.of("klingon", "de mars"));
		System.out.println(rb.getString("hello_message"));
	}
	
	public static void main2(String[] args) {		
		ResourceBundle rb = ResourceBundle.getBundle("demo.i18n.MyTrad");
		System.out.println(rb.getString("hello_message"));
	}
}
