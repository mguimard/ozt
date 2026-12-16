package demo.exceptions;

public class Weird {
	
	static class E1 extends Exception{}
	
	static void f() throws E1 {
		try {
			throw new E1();
		} catch(Exception e) {
			//e = new E1();
			//Exception ee = new E1()
			throw e;
		}
	}
	
	public static void main(String[] args) {
		
		try {
			f();
		} catch (E1 e) {
			
		}
	}

}
