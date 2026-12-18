package demo.threads;

import static demo.threads.Utils.printCurrentThreadId;
import static demo.threads.Utils.sleep;

import java.util.concurrent.Executors;

public class ExecutorsLifecycle {
	
	public static void main(String[] args) {
		
		Runnable r = () -> {
			System.out.println("hello");
			sleep(1000);
		};
		
		var es = Executors.newFixedThreadPool(10);
		
		es.submit(r);
		es.submit(r);
		es.submit(r);
		es.submit(r);
		
		es.close(); // block
		
		//es.submit(r); // boom! RejectedExecutionException
		
		System.out.println("Fin de programme");
		
	}

}
