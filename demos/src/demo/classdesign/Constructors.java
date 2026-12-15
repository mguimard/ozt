package demo.classdesign;

class Aliment {
    public Aliment(String category) { // masqué le contructeur vide

    }
}

class Pizza extends Aliment {
    float price;

    /*
     * public Pizza(int quantity) {
     * Pizza("reine");
     * }
     */

    /*
     * void Pizza(String s) {
     * }
     */

    //
    public Pizza(String name) {
        super("plat");
        // super("tomate"); // 1 seule seule fois super

        // super()
    } // masqué le contructeur vide

    public Pizza(float price) {
        // System.out.println("hello");
        // this.price = price;
        super("plat");
        // this("reine"); // pas de this et super
    }

}

public class Constructors {
    public static void main(String[] args) {
        Pizza p = new Pizza(12.f);
        System.out.println(p);
    }

}
