package demo.textblocks;

public class TextBlocksBasics {
	
	public static void main(String[] args) {
		
		String t = "hello\nworld\njava";
		System.out.println(t);
		
		String json = """
			    {
			      "name": "Alice",
			      "age": 30
			    }
			    """;
		
		String sql = """
				SELECT * FROM User
				WHERE id = "alice"
				ORDER BY age ASC
				""";
		
		System.out.println(json);
		
		
		String oneLine = """
				This text\shas \
				only one line and this is a slash \\
				""";
		
		System.out.println(oneLine);
	}
	
}
