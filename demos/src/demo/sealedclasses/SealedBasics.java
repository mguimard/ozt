package demo.sealedclasses;

/*
abstract class Animal {}
final class Dog extends Animal{}
class Square extends Animal{}
*/

sealed interface Drawable permits Shape {
	void draw();
}

sealed class Shape implements Drawable permits Triangle, CustomShape, Rectangle {
	public void draw() {};
}

final class Triangle extends Shape{}
non-sealed class CustomShape extends Shape {}
sealed class Rectangle extends Shape permits Square {}
final class Square extends Rectangle{}

class Patate extends CustomShape{}

class Pizza{}


public class SealedBasics {

	public static void main(String[] args) {
		Shape t = new Triangle();
		
		switch (t) {
			case Patate p : break;
			//case Pizza p : break;
			
			default:
			throw new IllegalArgumentException("Unexpected value: " + t);
		}
		
	}
	
}
