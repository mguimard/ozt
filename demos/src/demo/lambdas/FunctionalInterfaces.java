package demo.lambdas;

@FunctionalInterface
interface Printer {
	static int i = 123;
	void print(Object something);
}

public class FunctionalInterfaces {

	public static void main(String[] args) {
		
		Printer p1 = (o) -> {
			System.out.println(o);
		};
		
		Printer p2 = new Printer() {			
			@Override
			public void print(Object o) {
				System.out.println(o);				
			}
		};
		
		p1.print("hello");
		p2.print("world");
	}
	
}
