package demo.exceptions;

public class Inheritence {
	
	static class AutreException extends Exception{}
	static class E1 extends Exception{}
	static class E2 extends E1{}
	
	static class Printer{
		void print() throws E1 {}
	}
	
	static class SuperPrinter extends Printer{
		@Override
		void print()  {}
	}
	
	public static void main(String[] args) throws E1 {
		
		Printer f = new SuperPrinter();
		
		try {
			f.print();
		} catch (E1 e) {
			
		}
		
		try {
			f.print();
		} finally {
			// ...
		}
		
	}

}
