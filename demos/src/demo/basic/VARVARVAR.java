package demo.basic;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

record Pizza(String name) {}
class Animal{}
class Cat extends Animal{}

@FunctionalInterface
interface Printer{
	void print(String i);
}

@FunctionalInterface
interface SuperPrinter{
	void whatever(String i);
}

public class VARVARVAR {
		
	public static void main(String[] args) {
		
		for(int i = 0; i < 10; i++) {
			
		}
		
		for(var i = 0; i < 10; i++) {
			
		}
		
		List<Animal> animals = List.of(new Cat());
		
		for (Animal a : animals) {
			
		}
		
		for (var a : animals) {
			
		}
		
		Animal[] animals2 = { new Cat() };
		var animals3 = new Animal[]{ new Cat() };
		
		for (var a : animals3) {
			
		}
		
		var ints = new int[] {1,2,3};
		for(var n : ints) {
			
		}
		
		var age = 21;
		
		var x = (Animal) null;		
	}
	
	
	public static void main3(String[] args) {
		Printer p = (s) -> {};
		SuperPrinter sp = (s) -> {};
		
		// var test = (s) -> {}; // KO
	}
	
	static class MySuperAPIARallongeDontJavaispasDideepPOurleNom{}
	
	public static void main2(String[] args) {
		var i = 12; // int
		byte b = 12;
		var s = "hello";
		
		// oui
		var x = new MySuperAPIARallongeDontJavaispasDideepPOurleNom();
		
		var l = LocalDate.of(2025, 1, 1);
		
		var p = new Pizza("reine");
		//p = "hello";
		
		var trucs = List.of("blah", 123, new Pizza("reine"));
		System.out.println(trucs.getClass());
		
		var animals = new ArrayList<>(Arrays.asList(new Animal(), new Cat()));
		System.out.println(animals);
		
		var var = var();
		
	}

	static String var() {
		return "var";
	}
	
}
