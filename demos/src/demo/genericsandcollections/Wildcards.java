package demo.genericsandcollections;

import java.util.List;

class Animal {}
class Cat extends Animal{}

public class Wildcards {
	public static void main(String[] args) {
		List<?> desTrucs = List.of(1L, "hello", new Cat());
		
		for(Object o : desTrucs) {
			
		}
		
		List<? super Cat> desTrucsPlusPrecis = List.of(new Object(), new Cat());
		
		for(Object o : desTrucsPlusPrecis) {
			
		}
		
		desTrucsPlusPrecis.add(new Cat());
		
		List<? extends Animal> animals = List.of(new Animal(), new Cat());
		for(Object o : animals) {
			
		}
		
		for(Animal o : animals) {
			
		}
		
		List<? super Cat> cats = List.of(new Cat());
		
		//consumes(cats);
		
		//animals.add(new Cat());
	}
	
	static void consumes(List<Cat> cats) {}
}


