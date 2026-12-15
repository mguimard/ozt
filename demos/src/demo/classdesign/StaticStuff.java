package demo.classdesign;

class D {
    static {
        System.out.println("3");
        // System.out.println(x);
    }
    static int x = 5;
    static {
        System.out.println("4");
        System.out.println(x);
    }

    {
        System.out.println("instance block 1 C");
    }
    {
        System.out.println("instance block 2 C");
    }

    public D() {
        System.out.println("new C");
    }
}

public class StaticStuff {

    // exécuté à la découverte de la classe par la JVM
    // static int i = 10 / 0;
    static {
        System.out.println("1");
    }

    public static void main(String[] args) {
        System.out.println("2");
        D d = new D();
        System.out.println(d);
        d = new D();
    }

}
