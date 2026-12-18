package demo.threads;

import static demo.threads.Utils.printCurrentThreadId;
import static demo.threads.Utils.sleep;

class MyBackgroundTask extends Thread {
	@Override
	public void run() {
		System.out.println("I'm a thread");
		printCurrentThreadId();		
	}
}

public class ThreadBasics {

	public static void main(String[] args) {
		System.out.println("A");
		Thread.startVirtualThread(() -> {
			System.out.println("Im a runnable in a virtual thread");
			printCurrentThreadId();	
		});
		sleep(1000);
		System.out.println("B");
	}
	
	public static void main3(String[] args) {
		Thread t1 = new MyBackgroundTask();
		Thread t2 = new MyBackgroundTask();
		
		t1.start();
		t2.start();
		
		System.out.println("Fin de programme");
	}
	
	
	public static void main2(String[] args) {
		printCurrentThreadId();
		
		Thread t = new Thread() {
			@Override
			public void run() {
				System.out.println("I'm a thread");
				printCurrentThreadId();				
			}
		};
		
		//t.run();
		t.start();
		t.start();// boom
		
		System.out.println("Fin de programme");
	}
	
}
