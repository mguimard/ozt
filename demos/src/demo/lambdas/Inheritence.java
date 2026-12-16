package demo.lambdas;

import java.util.function.Consumer;
import java.util.function.Supplier;

@FunctionalInterface
interface MyStringConsumer extends Consumer<String>{	
}

//@FunctionalInterface
interface MyDoubleSupplier extends Supplier<Double> {
	@Override	
	default Double get() {	
		return Math.random();
	}
}

public class Inheritence {

	public static void main(String[] args) {
		MyStringConsumer showSize = (s) -> System.out.println(s.length());		
		showSize.accept("hello");
		
		/*MyDoubleSupplier rand = () -> {
			return 123L;
		};*/
	}
}
