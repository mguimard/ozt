package demo.threads;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Callable<T> => renvoie type T 
// Runnable => renvoie void
import static demo.threads.Utils.printCurrentThreadId;
import static demo.threads.Utils.sleep;

public class CallableRunnable {
	
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		Callable<String> computeSomeData = () -> {
			sleep(1000);
			return "hello threads";
		};
		
		List<Callable<String>> tasks = List.of(
				computeSomeData,
				computeSomeData,
				computeSomeData,
				computeSomeData,
				computeSomeData,
				computeSomeData,
				computeSomeData
		);
		
		var es = Executors.newFixedThreadPool(16);
		List<Future<String>> results = es.invokeAll(tasks); // block
		
		for(var f : results) {
			System.out.println(f.get());
		}
		
	}
	
	public static void main4(String[] args) throws InterruptedException, ExecutionException {
		
		Callable<String> computeSomeData = () -> {
			sleep(1000);
			return "hello threads";
		};
		
		var es = Executors.newFixedThreadPool(2);
		Future<String> result = es.submit(computeSomeData);
		String s = result.get();
		
		System.out.println(s);
	}
	
	public static void main3(String[] args) throws InterruptedException, ExecutionException {
		Runnable r = () -> {
			System.out.println("Im a runnable");
			printCurrentThreadId(); 
			sleep(1000);
			// return ... ?
		};
		
		var es = Executors.newFixedThreadPool(2);
		
		System.out.println("Starting task");
		
		Future<?> result = es.submit(r);
		Object o = result.get(); // block
		System.out.println(o); // null
		
		System.out.println("Fin de programme");
	}
	

	public static void main2(String[] args) {
		Runnable r = () -> {
			System.out.println("Im a runnable");
			printCurrentThreadId(); // ?
		};
		
		//r.run();
		//var es = Executors.newFixedThreadPool(2);
		//var es = Executors.newCachedThreadPool();
		var es = Executors.newVirtualThreadPerTaskExecutor();
		
		for(int i = 0; i < 10_000_000; i++) {
			es.submit(r);
		}
		
		/*
		es.submit(r);
		es.submit(r);
		es.submit(r);		
		es.submit(r);
		es.submit(r);
		es.submit(r);
		es.submit(r);		
		es.submit(r);
		es.submit(r);*/	
		
	}
}
