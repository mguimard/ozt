package demo.classdesign;

//......
// 1 seule méthode abstract
@FunctionalInterface
interface CanEat {
	/* public abstract */void eat();
	// void poop();
}

class Animal {

	// @Override
	void sayHello() {
		System.out.println("default");
	}

	private void f() {
	}

	// @Override
	public String toString2() {
		return "animal";
	}

	@Override
	public int hashCode() {

		return 79;
	}
}

final class Dog extends Animal implements CanEat {
	void sayHello() {
		System.out.println("woof");
	}

	@Override
	public void eat() {
	}

	@Override
	public int hashCode() {
		return 10 + super.hashCode();
	}

	// not an override !
	private void f() {
	}
}

// class C extends Dog{}

public class Inheritence {
	public static void main(String[] args) {
		Animal a = new Dog();
		a.sayHello();

		System.out.println(a); // package.classname@hashcode

		/// anonymous
		CanEat medor = new CanEat() {
			@Override
			public void eat() {

			}
		};

		CanEat felix = () -> {
			System.out.println("miam");
		};
		felix.eat();

	}
}
