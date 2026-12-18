package demo.threads;

import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

class YoutubeVideo {
	// pas thread safe
	int likes = 0;
	
	// V1 du fix
	AtomicInteger ai_likes = new AtomicInteger(0);
	
	// V2 du fix
	int likes_2 = 0;
	synchronized void increment() {
		likes_2++;
		System.out.println("inc");
		Utils.sleep(1);
	}
}

public class Safe {

	public static void main(String[] args) {
		
		var video = new YoutubeVideo();
		
		Runnable addLike = () -> {
			video.likes++;
			video.ai_likes.getAndIncrement();
			video.increment();
		};
		
		var es = Executors.newVirtualThreadPerTaskExecutor();
		
		for(var i = 0; i < 10_000; i++) {
			es.submit(addLike);
		}
		
		System.out.println(video.likes); // 1 -> 10 000
		System.out.println(video.ai_likes.get()); // 10 000
		System.out.println(video.likes_2); // 10 000
		
		Utils.sleep(15000);
		System.out.println("Fin de programme");
	}
	
}
