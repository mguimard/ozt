package demo.lambdas;

import java.lang.foreign.Linker.Option;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

class MyException extends RuntimeException{}

public class StreamsBasics {
	public static void main(String[] args) {
		Stream<Integer> s = List.of(1,2,3).stream();
		
		System.out.println(s.count());
		
		System.out.println(Optional.empty()); // Optional.empty
		//System.out.println(Optional.of(null)); // boom
		System.out.println(Optional.of(123)); // 
		System.out.println(Optional.ofNullable(null));
		
		//System.out.println(s.count()); //System.out.println(s.count());
		
		Optional<Integer> maybeAnInt = List.of(1,2,3).stream().findFirst();
		
		if(maybeAnInt.isPresent())
			maybeAnInt.get();
		
		int result = maybeAnInt.orElse(42);
		int result2 = maybeAnInt.orElseThrow(MyException::new);
		
		Optional<Integer> o = List.of(1,2,3).stream().findAny();
		
		Predicate<Integer> isOdd = (i) -> i %2 == 1; 
		
		List.of(1,2,3)
		.stream()
		.parallel()
		.map(i -> i + 1)
		.map(i -> i + 1)
		.filter(isOdd)
		.forEachOrdered(System.out::println);
		
		int sum = List.of(1,2,3).stream().reduce(10, (i, acc) -> i + acc);
		System.out.println(sum);
		
	}
}
