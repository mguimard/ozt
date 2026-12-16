package demo.lambdas;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public class Combinaisons {
	public static void main(String[] args) {
		
		UnaryOperator<Integer> add2 = (i) -> i + 2;
		UnaryOperator<Integer> multBy3 = (i) -> i * 3;
		
		Function<Integer, Integer> megaOperation = add2.andThen(multBy3);
		Function<Integer, Integer> megaOperation2 = add2.compose(multBy3);
		
		int result = megaOperation.apply(2);
		System.out.println(result);
		
		int result2 = megaOperation2.apply(2);
		System.out.println(result2);
		
	}
}
