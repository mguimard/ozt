package demo.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Objects;

class Pizza implements Serializable {
	private static final long serialVersionUID = -3288888650946656190L;
	
	String name;
	float price;
	
	public Pizza(String name, float price) {
		super();
		this.name = name;
		this.price = price;
	}
	
	@Override
	public String toString() {
		return name + " " + price;	
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, price);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Pizza other = (Pizza) obj;
		return Objects.equals(name, other.name) && Float.floatToIntBits(price) == Float.floatToIntBits(other.price);
	}
	
	
}

public class StreamBasics {
	
	public static void main(String[] args) throws IOException {			
		
		var copy = new File("/tmp/ozt/fichier-copy.txt");
		
		if(!copy.exists()) {
			copy.createNewFile();
		}
		
		try(var fis = new FileInputStream("/tmp/ozt/fichier.txt");
				var fos = new FileOutputStream("/tmp/ozt/fichier-copy.txt")){
			
			/*int i;
			
			while((i = fis.read()) != - 1) {
				fos.write(i);
			}*/
			int bytesRead;
			
			byte[] buffer = new byte[10];
			while((bytesRead = fis.read(buffer)) != -1) {
				System.out.println("Bytes read: " + bytesRead);
				fos.write(buffer);				
			}		
			
			
		}
	}
	
	
	
	
	public static void main5(String[] args) throws IOException, ClassNotFoundException {
		
		Pizza p = new Pizza("Reine", 10.5f);
		
		try(var fos = new FileOutputStream("/tmp/ozt/fichier.txt");
				var oos = new ObjectOutputStream(fos)){
			
			oos.writeObject(p);
		}
		
		try(var fis = new FileInputStream("/tmp/ozt/fichier.txt");
				var ois = new ObjectInputStream(fis)){
			Object o = ois.readObject();
			if(o instanceof Pizza p2) {
				System.out.println(p2); // Reine 10.5
				System.out.println(p == p2); // false
				System.out.println(p.equals(p2)); // true
			}
		}
		
	}
	
	public static void main4(String[] args) throws IOException {
				
		try( var fos = new FileOutputStream("/tmp/ozt/fichier.txt") ;
				var dos = new DataOutputStream(fos); ){
			dos.writeInt(1); // 00000000 00000000 00000000 00000001
		}
		
		try( var fis = new FileInputStream("/tmp/ozt/fichier.txt") ;
				var dis = new DataInputStream(fis); ){
			System.out.println(dis.readByte()); // 0
			System.out.println(dis.readByte()); // 0
			System.out.println(dis.readByte()); // 0
			System.out.println(dis.readByte()); // 1
			
			System.out.println(dis.readByte()); // ?
		} catch(EOFException e) {
			System.out.println("End of file !");
		}		
	}
	
	
	public static void main3(String[] args) throws IOException {
		
		try(var fos = new FileOutputStream("/tmp/ozt/fichier.txt")){
			fos.write(65);
			fos.write('B');
			// fos.close()
		}
		
		try(var fis = new FileInputStream("/tmp/ozt/fichier.txt")){
			int i ;
			
			while((i = fis.read()) != - 1) {
				System.out.println((char) i);
			}
			
			// fis.close();
		}
		
	}
	
	public static void main2(String[] args) throws IOException {		
		File f = new File("/tmp/ozt/fichier.txt");
		System.out.println(f); // /tmp/ozt/fichier.txt
		File f2 = new File("/tmp/ozt/music.mp3");
		System.out.println(f2);
		System.out.println(f2.exists()); // false
		
		f2.createNewFile();
	}
}
