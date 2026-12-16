package demo.lambdas;

import java.time.Duration;
import java.util.List;

public class ParallelStreams {
	
	public static void main(String[] args) {
		List.of(null).stream().findAny();
	}

	public static void main2(String[] args) throws InterruptedException {
	
		List<Integer> ints = List.of(1,2,3);
		
		System.out.println(ints.stream().parallel()
				.filter(i -> {System.out.println(Thread.currentThread().threadId() + " : "+ i); return i >= 2;})
				.findFirst());
		
		
		ints.stream().parallel().forEachOrdered(System.out::println);  
		
		ints.stream().parallel().findAny();
		
		System.out.println("Fin");
		Thread.sleep(Duration.ofSeconds(1));
		
	}
	
}
