package demo.lambdas;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Pizza{
	private String name;
	private String sauce;

	Pizza(String name, String sauce){
		this.name = name;
		this.sauce = sauce;
	}
	
	public String getName() {
		return name;
	}
	
	public String getSauce() {
		return sauce;
	}
	
	@Override
	public String toString() {
		return name;
	}
}

public class StreamCollectors {
	
	public static void main(String[] args) {
		
		List<Pizza> pizzas = List.of(
			new Pizza("Reine", "Tomate"),
			new Pizza("Chorizo", "Tomate"),
			new Pizza("Saumon", "Crème"),
			new Pizza("Savoyarde", "Crème")
		);
		
		Map<String, List<Pizza>> pizzasBySauce = 
				pizzas
				.stream()
				.collect(Collectors.groupingBy(Pizza::getSauce));
		
		System.out.println(pizzasBySauce);
				
	}
	
	
	public static void main2(String[] args) {
		String s = List.of("alice", "bob").stream().collect(Collectors.joining(","));
		System.out.println(s);
		
		List.of("alice", "bob", "bob").stream().collect(Collectors.toSet());
		
	}
}
