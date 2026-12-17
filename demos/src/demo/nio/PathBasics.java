package demo.nio;

import java.util.List;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.stream.Stream;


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

public class PathBasics {
	
	public static void main(String[] args) {
		System.out.println( Paths.get("coucou/relatif").toAbsolutePath());
	}
	
	public static void main7(String[] args) throws IOException {
		
		Pizza p = new Pizza("Reine", 10.5f);
		
		Path path = Paths.get("/tmp/ozt/fichier.txt");
		
		try(var oos = new ObjectOutputStream(Files.newOutputStream(path))){
			oos.writeObject(p);
		}		
	}
	
	public static void main6(String[] args) throws IOException {
		
		BiPredicate<Path, BasicFileAttributes> checkMp3 = (p, a) -> {
			//p.endsWith(".mp3")
			return p.toString().endsWith(".mp3") && a.size() > 10 ;
		};
		
		// /tmp/ozt/music.mp3
		Files.find(Paths.get("/tmp/ozt"), 2, checkMp3)
			.forEach(System.out::println);
	}
	
	public static void main5(String[] args) throws IOException {
		
		Stream<Path> paths = Files.walk(Paths.get("/tmp/ozt"));
				
		List<List<String>> allFilesAsStrings = paths
		 .filter(p -> !Files.isDirectory(p))
		 .map(p -> {
			try {
				return Files.readAllLines(p);
			} catch (IOException e) {
				return List.of("");
			}
		})
		 .toList();
		 //.forEach(System.out::println);
		System.out.println(allFilesAsStrings);
		
	}
	
	public static void main4(String[] args) throws IOException {
		Path p = Paths.get("/tmp/ozt/fichier.txt");
		
		if(!Files.isReadable(p)) System.out.println("Not readable");
		
		if(Files.exists(p) && Files.isReadable(p)) {
			String firstLine = Files.lines(p).findFirst().get();
			System.out.println(firstLine);
		}
	}
	
	public static void main3(String[] args) {
		
		Path p1 = Paths.get("/A/B/C/D");
		Path p2 = Paths.get("/A/B/E/F");
		
		System.out.println(p1.relativize(p2)); // cd ../../E/F
		System.out.println(p2.relativize(p1)); // cd ../../E/F
		
	}
	
	
	public static void main2(String[] args) {
		Path p = Paths.get("/tmp/ozt/fichier.txt");
		Path p2 = Paths.get("/tmp/ozt/fichier-existepas.txt");
		
		
		System.out.println(p); // le chemin
		System.out.println(p2); // le chemin
		
		System.out.println(p.getNameCount()); // 3
				
		Path p3 = Paths.get("/A/B/C/D/E/F/G/H");
		System.out.println(p3.subpath(2, 5)); // C/D/E
		System.out.println(p3.subpath(5, 9)); // boom		
		
	}

}

