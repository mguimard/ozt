package demo.classdesign;

class A {}
class B extends A{}

@FunctionalInterface
interface Printer<Truc extends A> {
	void show(Truc t);
}

public class FuncIntf {

	public static void main(String[] args) {
		
		Printer p = (x) -> {
			System.out.println(x);
		};
		
		p.show(new A());
		
		Integer i = (int) 12;
		int j = 13;
		
	}
}
