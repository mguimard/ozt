package demo.threads;

public class Utils {
	static void sleep(int ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {			
		}
	}
	
	static void printCurrentThreadId() {
		System.out.println(Thread.currentThread().threadId());
	}
}
