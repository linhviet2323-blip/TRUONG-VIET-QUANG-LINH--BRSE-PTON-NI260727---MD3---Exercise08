package Ex8_3;

public class Main {
    static void main(String[] args) {
        Circle c = new Circle();
        c.setColor("Red");
        Rectangle r = new Rectangle();
        r.setColor("Blue");
        Square s = new Square();
        s.setColor("Green");
        c.displayInfo();
        System.out.println();
        r.displayInfo();
        System.out.println();
        s.displayInfo();

    }
}
