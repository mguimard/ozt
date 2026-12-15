package demo.genericsandcollections;

import java.util.Arrays;
import java.util.stream.IntStream;

public class PrimitiveStreams {
	
	public static void main(String[] args) {
		String[] names = {"alice", "charlie","bob"};
		Arrays.stream(names).sorted((a,b) -> a.compareTo(b))
			.forEach(System.out::println);
	}
	
	public static void main2(String[] args) {
		String name = "Alice";
		IntStream s = name.chars();
		s.forEach(System.out::println); // ok - operation terminale d'un stream		
		s.forEach(System.out::println); // KO, le stream est fermé
		
		s.boxed().toList();
	}
}
