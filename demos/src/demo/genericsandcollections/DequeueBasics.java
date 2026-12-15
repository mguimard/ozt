package demo.genericsandcollections;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeueBasics {

	public static void main(String[] args) {
		
		Deque<Integer> ints = new ArrayDeque<Integer>();
		
		ints.push(1);
		ints.push(2);
		ints.push(3);
		
		System.out.println(ints);
		
		Integer i = ints.pop();
		
		System.out.println(i); // 3
		
		
	}
	
}
