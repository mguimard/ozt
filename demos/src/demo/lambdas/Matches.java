package demo.lambdas;

import java.util.List;

public class Matches {
	
	public static void main(String[] args) {
		
		List<Integer> ints = List.of();
		
		boolean b = ints.stream().anyMatch(i ->  i > 0); // false
		boolean b2 = ints.stream().allMatch(i ->  i > 0); // true
		boolean b3 = ints.stream().noneMatch(i ->  i > 0); // true 
		
	}

}
