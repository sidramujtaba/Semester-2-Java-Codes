import java.util.*;

public void main(String[] args) {
    GeometricObjects geometricObjects = new GeometricObjects("Green" ,true );
    System.out.println(geometricObjects); // alternate toString

    Circle circle = new Circle(5.5, "Red", true);  // custom/parametrized constructor
    circle.printCircle();

    Rectangle rectangle = new Rectangle(12.0, 23.9, "Blue", false);
    System.out.println(rectangle); // instead of rectangle.getColor
    System.out.println("Area:" + rectangle.getPerimeter());

}