package demo.genericsandcollections;

import java.util.ArrayList;
import java.util.List;

class Pizza{}
class Kebab{}

// T pour Type (T, U, V)
// E pour Element
// K pour Key

class Box<Truc, Muche>{
	
	Truc t;
	
	Box(Truc t){
		this.t = t; 
	}
	
	Truc get() {
		return t;
	}
}

// masquage du vrai type String
class Box2<String> {
	public Box2(String s) {
		System.out.println(s instanceof String); // true
		//System.out.println(s.toUppercase());
	}
}

class T{}
class Box3<T>{
	
}

class Box4<Box4>{
	
}
//class Box5<public>{}


public class Generics {
	public static void main(String[] args) {
		
		Box2<Integer> b = new Box2<>(1);		
		
		Box<Pizza, Integer> boiteAPizza = new Box<>(new Pizza());
		Pizza p = boiteAPizza.get();
		
		List<Integer> ints = new ArrayList<>();
		
		ints.add(1);
		ints.add(2);
		ints.add(3);
	}
}
