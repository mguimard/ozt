package demo.io;

import java.io.File;

public class Traversing {
	
	static File root = new File("/tmp/ozt"); 
	
	public static void main(String[] args) {
		System.out.println(root.exists());
		
		System.out.println(File.separator);
		
		for(File f : root.listFiles()) {
			System.out.println(f);
			System.out.println(f.isDirectory());
			System.out.println(f.getName());
			System.out.println(f.getAbsolutePath());
						
			if(f.getName().endsWith(".mp3")) {
				f.delete();
			}
			//if()
		}
	}

}
