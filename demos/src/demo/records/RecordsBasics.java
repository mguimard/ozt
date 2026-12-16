package demo.records;

import java.util.Objects;


class UserVersionClass {
	private String name;
	private int age;
	public UserVersionClass(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	public String name() {
		return name;
	}
	public int age() {
		return age;
	}
	@Override
	public int hashCode() {
		return Objects.hash(age, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UserVersionClass other = (UserVersionClass) obj;
		return age == other.age && Objects.equals(name, other.name);
	}
	@Override
	public String toString() {
		return "UserVersionClass[name=" + name + ", age=" + age + "]";
	}
}


record User(String name, int age) {
	
	public User {
		if(age < 0) throw new IllegalArgumentException("Age cannot be negative");
	}
	
	void sayHello() {
		System.out.println("hello " + name);
	}
	
	void incrementAge() {
		//age++; // KO
	}
}

class Users {
	static User IncrementUser(User u) {
		return new User(u.name(), u.age()  + 1 );
	}
}

interface PeutRouler{
	void roule();
}

class Vehicule{}

record Voiture(String model) implements PeutRouler /*extends Vehicule*/ {
	@Override
	public void roule() {
			
	}
}


record R() {
	static String t = "hello";	
}


// class Twingo extends Voiture{}

public class RecordsBasics {
	
	public static void main(String[] args) {
		User u = new User("alice", 25);
		System.out.println(u);
		User u2 = new User("alice", 26);
		System.out.println(u.equals(u2));
		
		System.out.println(u.name());
		System.out.println(u.age());
		
		Object o = u;
		
		switch(o) {
			case User(String name, int age) when name == "alice" :
				System.out.println("This is alice");
			break;
			
			case Voiture(String model) when model.startsWith("A"): 
				System.out.println("Voiture qui commence par A");
			break;
			
			default: break;
		}
		
	}
}











