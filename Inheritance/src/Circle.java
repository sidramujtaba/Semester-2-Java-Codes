public class Circle extends GeometricObjects {
    private double radius;

    public Circle(){
        super(); // this is to call the default constructor of parent class
                 // super is written as first statement in a constructor

                 // you can also call parametrized constructor of parent class by super(parameters)
        this.radius =1.0;

    }
    public Circle(double radius){
        super();
        this.radius = radius;
    }
    public Circle(double radius, String color, boolean filled){
        super(color, filled); // calling parametrized constructor of parent class
        this.radius = radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }
    public double getArea(){
        return Math.PI * Math.pow(radius,2);
    }
    public double getPerimeter(){
        return 2*Math.PI*radius;
    }
    public double getDiameter(){
        return 2*radius;
    }
    public void printCircle(){
        System.out.println("Geometric Objects information \n" +
                "Color:" + getColor() + "\n" +
                "filled:" + isFilled() + "\n" +
                "Date:" + getDateCreated() + "\n"+
                "Area:" + getArea() +"\n"+
                "Perimeter"+ getPerimeter() + "\n"+
                "Diameter" + getDiameter());
    }
}
