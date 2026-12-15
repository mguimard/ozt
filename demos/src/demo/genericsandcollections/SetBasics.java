package demo.genericsandcollections;

import java.util.HashSet;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

class Product implements Comparable<Product> {
	float price;
	public Product(float p) {
		this.price = p;
	}
	
	@Override
	public int hashCode() {	
		return (int) price;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(obj == null)
			return false;

		if(obj instanceof Product p) {
			return p.price == price;
		}
		
		return false;	
	}
	
	@Override
	public String toString() {	
		return "" + price;
	}
	
	@Override
	public int compareTo(Product other) {
		// 
		return (int)price - (int)other.price;
	}
}

public class SetBasics {
	
	public static void main(String[] args) {
		NavigableSet<Product> products = new TreeSet<Product>();
		products.add(new Product(10.f));
		products.add(new Product(12.f));
		products.add(new Product(14.f));
		products.add(new Product(16.f));
				
		System.out.println(products.headSet(new Product(14.f))); // 10, 12
		System.out.println(products.tailSet(new Product(14.f))); // 14, 16		
		System.out.println(products.subSet(new Product(12.f), new Product(16.f))); // 12, 14
		
		// System.out.println(products.headSet(null)); // boom
		
	}
	
	public static void main3(String[] args) {
		/*Set<Product> products = new TreeSet<Product>((a,b) -> {
			return (int)a.price - (int)b.price;
		});*/
		
		Set<Product> products = new TreeSet<Product>();
		products.add(new Product(10.f));
		products.add(new Product(10.f));
		products.add(new Product(12.f));
		products.add(null);
		
		
		System.out.println(products); //
	}

	public static void main2(String[] args) {		
		Set<Product> products = new HashSet<Product>();
		
		products.add(new Product(10.f));
		products.add(new Product(10.f));
		products.add(new Product(12.f));
		
		System.out.println(products.size()); // 2 si hashcode et equals implémentés
	}
	
}
