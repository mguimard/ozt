package demo.threads;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

class Participant extends Thread {
	
	private CyclicBarrier feuille;
	
	public Participant(CyclicBarrier feuille) {
		this.feuille = feuille;
	}
	
	@Override
	public void run() {
		Utils.sleep((int)(Math.random() * 10000));
		
		System.out.println("Signature en cours...");
		try {
			feuille.await();
		} catch (InterruptedException | BrokenBarrierException e) {			
		}
	}	
}

class Formation implements Runnable {	
	
	@Override
	public void run() {
		System.out.println("Formation démarrée");
		Utils.sleep(5000);
		System.out.println("Fin de la session");		
	}
}

public class CB {

	public static void main(String[] args) {
		
		var f = new Formation();
		var feuilleEmargement = new CyclicBarrier(2, f);
		
		var igor = new Participant(feuilleEmargement);
		var thomas = new Participant(feuilleEmargement);
		var wissam = new Participant(feuilleEmargement);
		
		igor.start();
		thomas.start();
		wissam.start();
		
		System.out.println("Fin de programme");
	}
	
}

