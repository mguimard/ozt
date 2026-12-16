package demo.lambdas;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

@FunctionalInterface
interface MySupplier<Truc> {
	Truc get();
}

@FunctionalInterface
interface MyConsumer<Truc> {
	void accept(Truc t);
}

@FunctionalInterface
interface MyMegaFunction<T,U,V,S,Q,P,O,R> {
	R apply(T t, U u, V v,S s,Q q,P p ,O o);
}

public class LambdaBasics {
	
	public static void main(String[] args) {
		
		List<String> strings = List.of("a" , "ab", "abc");
		
		Function<String, Integer> search = s -> s.indexOf("c");
		ToIntFunction<String> searchv2 = s -> s.indexOf("c");
		
		String text = "a";
		ToIntFunction<String> func = text::indexOf;
		
		List<Integer> indices = strings.stream().map(s -> s.indexOf("c")).toList();
		List<Integer> indices2 = strings.stream().map(search).toList();

	
		System.out.println(indices);
		
		int i = 1;
		char c = (char)(i + i);
		
		Integer n = 2;
		Character c2 = (char) (n + n); 
		
		
	}
	
	public static void main3(String[] args) {
		List.of("alice", "bob", "bob")
		.stream()
		.filter(s -> {System.out.println("Filter1: " + s); return true;})
		.distinct()
		.filter(s -> {System.out.println("Filter2: " + s); return true;})
		.forEach(System.out::println);
		
	}
	
	
	public static void main2(String[] args) {
		
		Double d = Math.random();
		
		Supplier<Double> rand = Math::random;
		System.out.println(rand.get());
		
		System.out.println("hello");
		Consumer<Object> log = System.out::println;
		
		log.accept(rand.get());		
		
		Function<String, Integer> getStringSize = (s) -> s.length();
		int l = getStringSize.apply("hello");
		System.out.println(l);
		
	}
}
