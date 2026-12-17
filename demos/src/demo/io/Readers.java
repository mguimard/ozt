package demo.io;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class Readers {

	public static void main(String[] args) throws IOException {
		try(
		var fis = new FileInputStream("/tmp/ozt/fichier.txt");
		var isr = new InputStreamReader(fis);
		var br = new BufferedReader(isr)
				) {
			br.lines()
				.map(String::toUpperCase)
				.forEach(System.out::println);			
		}		
		
	}
}
