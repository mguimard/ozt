package demo;

class C {
    static {
        System.out.println("C");
    }
}

public class StaticStuff {

    // exécuté à la découverte de la classe par la JVM
    // static int i = 10 / 0;
    static {
        System.out.println("MAIN");
    }

    public static void main(String[] args) {
        System.out.println("Hello");
        C c = null;
        System.out.println(c);
    }

}
