package demo.lambdas;

import java.util.function.Predicate;

public class Predicates {

	public static void main(String[] args) {
		Predicate<String> startsWithA = (s) -> s.toLowerCase().startsWith("A");
		Predicate<String> startsWithB = (s) -> s.toLowerCase().startsWith("B");
		
		System.out.println(startsWithA.negate().or(startsWithB.negate()).test("hello"));
		
		
	}
}
