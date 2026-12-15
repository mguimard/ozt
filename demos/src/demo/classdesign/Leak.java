package demo.classdesign;

class A {
    B b;
}

class B {
    A a;
}

public class Leak {

    public static void main(String[] args) {
        doSomething();
    }

    static void doSomething() {
        A a = new A();
        B b = new B();
        a.b = b;
        b.a = a;
    }
}
