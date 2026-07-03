public class Main {
    public static void main(String[] args) {

        //GeometricObject geometricObject = new GeometricObject();

        Circle c1 = new Circle();
        System.out.println(c1);

        System.out.println();

        Circle c2 = new Circle(2.5);
        System.out.println(c2);

        System.out.println();

        Circle c3 = new Circle(2.5, "Red", true);
        System.out.println(c3);

        System.out.println();

        Rectangle r1 = new Rectangle();
        System.out.println(r1);

        System.out.println();

        Rectangle r2 = new Rectangle(2.5, 1.5);
        System.out.println(r2);

        System.out.println();

        Rectangle r3 = new Rectangle(4.5, 5.5, "Blue", true);
        System.out.println(r2);

        GeometricObject[] geo = new GeometricObject[5];
        geo[0] = new Circle();

    }
}
