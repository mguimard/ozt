package demo.genericsandcollections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public class ListBasics {
	
	
	public static void main(String[] args) {
		List<String> names = new ArrayList<String>(List.of("alice","alicia","bob", "bib"));

		ListIterator<String> it = names.listIterator(2);
		
		while(it.hasNext()) {
			System.out.println("hello " + it.next());
			System.out.println("hello " + it.next());
		}
		
		it = names.listIterator(2);
		while(it.hasNext()) {
			System.out.println("Removing " + it.next());
			it.remove();
		}
		
		/*
		for(String name : names) {
			if(name.startsWith("a"))
				names.remove(name);
		}*/
		
		System.out.println(names);
	}
	
	
	public static void main6(String[] args) {
		// lambdas
		// predicate		
		Predicate<Integer> isOdd = (i) -> i % 2 == 1;
		List<Integer> ints = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
		ints.removeIf(isOdd); 	
		System.out.println(ints);
		
		UnaryOperator<Integer> multBy2 = (i) -> i * 2;
		ints.replaceAll(multBy2);
		System.out.println(ints);
		
	}
	
	public static void main5(String[] args) {
		List<Integer> ints = List.of(1,2,3);
		// lire...
	}
	
	public static void main4(String[] args) {
		List<Integer> ints = Arrays.asList(1, 2, 3);
		ints.add(4); // UnsupportedOperationException
		ints.remove(0); // UnsupportedOperationException
		System.out.println(ints);
	}
	
	public static void main3(String[] args) {
		List<Character> chars = List.of('A', 'B', 'C');
		chars.remove('A'); // char => int (65)
		chars.remove(Character.valueOf('A'));
		System.out.println(chars);
	}
	
	public static void main2(String[] args) {
		List<Integer> ints = new ArrayList<Integer>();
		ints.add(1);
		ints.add(2);
		ints.add(3);
		
		//ints.remove(3);//boom
		// remove(index)
		// remove(object)
		
		ints.remove(Integer.valueOf(3));
		
		System.out.println(ints);
	}
}
