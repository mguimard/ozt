package demo.classdesign;

public class FuncIntf {

	static class A {}
	static class B extends A{}
	
	@FunctionalInterface
	interface Printer<Truc extends A> {
		void show(Truc t);
	}

	public static void main(String[] args) {
		
		Printer p = (x) -> {
			System.out.println(x);
		};
		
		p.show(new A());
		
		Integer i = (int) 12;
		int j = 13;
		
	}
}
