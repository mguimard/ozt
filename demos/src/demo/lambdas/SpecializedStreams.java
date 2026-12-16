package demo.lambdas;

import java.util.stream.IntStream;

public class SpecializedStreams {
	
	public static void main2(String[] args) {
		final int i[] = {0};
		IntStream s = IntStream.generate(() -> i[0]++);
		
		s.takeWhile(n -> n < 20).forEach(System.out::println);
		
		//int sum = s.limit(10).sum();		
		
	}
}
