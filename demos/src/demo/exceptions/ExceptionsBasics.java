package demo.exceptions;

import java.io.IOException;
import java.text.DateFormat;
import java.time.LocalDate;
import java.util.Date;

abstract class PizzaException extends Exception{}
final class PizzaPasCuiteException extends PizzaException{}
final class PizzaPerdueException extends PizzaException{}


public class ExceptionsBasics {
	
	static void getPizza() throws PizzaException{}
	
	public static void main(String[] args) {
		
		try {
			getPizza();
		}		
		catch (PizzaPasCuiteException | PizzaPerdueException e) {
			
		} 
		catch (PizzaException e) {
			
		}
		catch(Exception e) {
			
		}
		
		
		try {
			getPizza();
		}
		catch (PizzaPasCuiteException e) {
			
		} 
		catch (PizzaPerdueException e) {
			
		} 
		catch (PizzaException e) {
			
		}
		
	}
	
	
	static class Cat{}
	static class Dog{}
	
	static void f() throws IOException {}	
	static void g() {}
	
	// int i = 1 / 0; 
	static {
		try {
		int i = 1 / 0;
		} catch(Exception e) {
			//System.out.println(e.getMessage());
			//System.out.println(e.getCause());			
		}
	}
	
	
	
	public static void main6(String[] args) {
		System.out.println("A");
		try {
			try {
				System.out.println("B");
				int i = 1 / 0;
				System.out.println("C");
			}catch (Exception e) {
				System.out.println("D");
				throw e;
			} finally {
				System.out.println("E");
			}
		} catch (Exception e) {
			System.out.println("F");
		} finally {
			System.out.println("G");
		}
		System.out.println("H");
	}
	
	
	public static void main5(String[] args) {
		System.out.println("Début de programme");
	}
	
	public static void main4(String[] args) throws IOException {
		f(); // ou try catch
		
		try {
			g();
		} catch (Exception e) {

		} finally {
			System.out.println("Toujours exécuté");
		}
		
		/*try {
			g();
		} catch (IOException e) {

		}*/
	}
	
	public static void main3(String[] args) {
		try {
			String s = null;
			s.trim();
		} catch (NullPointerException e) {
			
		}
	}
	
	public static void main2(String[] args) {
		try {
			/// du code
		} catch (OutOfMemoryError e) {
			// 
		}

		Object c = new Cat();
		Dog g = (Dog) c;
		
		LocalDate.parse("invalde date here");
	}
}
