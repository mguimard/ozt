package demo.genericsandcollections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

class Person implements Comparable<Person>{
	String name;
	Person(String name){ this.name = name;}
	@Override
	public String toString() {
	  return name;
	}
	@Override
	public int hashCode() {
			return name.hashCode();
	}
	@Override
	public boolean equals(Object obj) {
	    if(obj == null) return false;
	    if(obj instanceof Person p) return p.name.equals(name);
		return false;
	}
	@Override
	public int compareTo(Person other) {		
		return other.name.compareTo(name);
	}
}

enum State {
	OPENED, CLOSED, HALF_OPENED;
	// 0, 1 ,2
}

public class MapBasics {
	
	public static void main(String[] args) {
		Map<State ,String> states = new TreeMap<State, String>();

		states.put(State.CLOSED, "Closed");
		states.put(State.CLOSED, "Closed");
		states.put(State.OPENED, "Opened");
		states.put(State.HALF_OPENED, "Half opened");
		
		System.out.println(states);
		
	}
	
	public static void main3(String[] args) {
		NavigableMap<Person, List<String>> persons = new TreeMap<>();
		
		persons.put(new Person("bob"), List.of("picasso"));
		persons.put(new Person("alice"), List.of("twingo", "tesla"));
		persons.put(new Person("alice"), List.of("clio", "berlingo"));
		persons.put(new Person("charlie"), List.of("lada"));
		
		System.out.println(persons.size()); // ?
		System.out.println(persons); // ?
		
		System.out.println(persons.headMap(new Person("barnie")));
		
	}
	
	
	
	public static void main2(String[] args) {		
		Map<Person, List<String>> persons = new HashMap<>();
		//		persons.put(null, List.of()); // ok
		
		persons.put(new Person("alice"), List.of("twingo", "tesla"));
		persons.put(new Person("alice"), List.of("clio", "berlingo"));
		
		persons.remove(null);
		persons.remove(new Person("Bob"));
		persons.remove(new Person("alice"));
		
		System.out.println(persons.size()); // ?
		System.out.println(persons); // ?
	}
}
