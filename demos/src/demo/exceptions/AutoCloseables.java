package demo.exceptions;

public class AutoCloseables {

	static class Reader implements AutoCloseable {
		String name;
		public Reader(String name) {
			this.name = name;
		}
		@Override
		public void close() {			
			System.out.println("CLOSE " + name);
			throw new RuntimeException("STOP " + name);
		}
	}
	
	public static void main(String[] args) {
		
		try(Reader r1 = new Reader("R1"); Reader r2 = new Reader("R2")){
			
			// du code..
			throw new NullPointerException("Truc is null");
						
			// r2.close() STOP R2
			// r1.close() STOP R1	
		} catch(Exception e){
			System.out.println(e.getMessage());
			System.out.println(e.getSuppressed().length);
			
			for(Throwable t : e.getSuppressed()) {
				System.out.println(t.getMessage());
			}
			
		} finally {
			//r.close(); // ko			
		}
		
	}
	
}
