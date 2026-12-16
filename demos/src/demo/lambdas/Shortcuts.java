package demo.lambdas;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

class User {
	String name;
	
	User(){}
	
	User(String name){
		this.name = name;		
	}
	
	User(String name, int age){
		this.name = name;		
	}
	
	public String getName() {
		return name;
	}
}

public class Shortcuts {
	public static void main(String[] args) {
		
		Consumer<Object> log = System.out::println;
	
		List<String> users = List.of("alice", "bob");
		
		List<User> list = users.stream()
			.map(User::new) // s -> new User(s) 
				.toList();
		
		List<String> listAsStrings = list.stream().map(User::getName).toList();
		
		
		Map<String,Integer> usersMap = new HashMap<String, Integer>();
		usersMap.put("alice", 25);
		usersMap.put("bob", 26);
		
		usersMap.entrySet().stream().map(entry -> new User(entry.getKey(), entry.getValue()));
	}
}
