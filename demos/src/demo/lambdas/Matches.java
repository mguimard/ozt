package demo.lambdas;

import java.util.List;
import java.util.stream.Stream;

public class Matches {
	
	public static void main(String[] args) {
		Stream<Integer> stream = Stream.iterate(1, i -> i + 1);
		
		final List[] l = { stream.map(i -> {
			System.out.println("Map : " + i + " : " + l[0].size());
			return i;
		}).filter(i -> i < Integer.MAX_VALUE)
		.toList()};
		
		System.out.println("Fin de programme " + l[0].size());
	}
	
	public static void main3(String[] args) {
		Stream<Integer> stream = Stream.iterate(1, i -> i + 1);
		
		boolean result = stream
				.map(i -> {
					System.out.println("Map : " + i);
					return i;
				})
				//.parallel()
				.anyMatch(i -> {
					
					System.out.println("ANYMATCH : " + i);
					return i > 5;
				});
		
		System.out.println(result);
	}
	
	public static void main2(String[] args) {
		
		List<Integer> ints = List.of();
		
		boolean b = ints.stream().anyMatch(i ->  i > 0); // false
		boolean b2 = ints.stream().allMatch(i ->  i > 0); // true
		boolean b3 = ints.stream().noneMatch(i ->  i > 0); // true 
		
	}

}
