package demo.exceptions;

class BaseE extends RuntimeException{
	public void f() {}
}


class MyException extends BaseE {
	public void log() {
		System.out.println("Logging MyException");
	}
}

class YourException extends BaseE {
	public void log() {
		System.out.println("Logging YourException");
	}
}

public class Question23 {

	public static void main(String[] args) {
		try {
			throw new MyException();
		} catch (MyException | YourException ex) {
			ex.f();
		}
	}
}
