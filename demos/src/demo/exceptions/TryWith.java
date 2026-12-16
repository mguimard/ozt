package demo.exceptions;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class TryWith {	
	
	static class MyResource implements AutoCloseable{
		@Override
		public void close() {}
	}
	
	public static void main(String[] args) {
		try(MyResource r = null){
			
			// r.close()
		}
		
		System.out.println("Fin de programme");
	}
	
	
	public static void main5(String[] args) {
		try(FileReader f = new FileReader("/existe/pas")){
			f.read();
		} catch (FileNotFoundException e) {
			// ...
		} catch (IOException e) {
			
		}
	}
	
	public static void main4(String[] args) {
		
		try(PrintWriter w = new PrintWriter(System.out)){
			
			w.println("hello from writer");
			
		} /*catch (IOException e) {

		}*/
		
	}
	
	

	public static void main3(String[] args) {
		
		AutoCloseable r2 = new MyResource();
		
		try(AutoCloseable r = new MyResource()){
			
			// r.close() 
		} catch (Exception e) {

		}
		
	}
	
	public static void main2(String[] args) {
		
		try(Scanner s = new Scanner(System.in)){
			String text = s.nextLine();
			System.out.println(text);
			// s.close()
			s.close();
		} 
		
	}
}
