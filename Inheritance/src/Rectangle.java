public class Rectangle extends GeometricObjects {
    private double height;
    private double width;

    public Rectangle(){
        super();
        this.height = 12;
        this.width = 20;
    }
    public Rectangle(double height, double width){
        super();
        this.height= height;
        this.width = width;
    }
    public Rectangle(double height, double width, String color, boolean filled){
        super(color, filled);
        this.height = height;
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getWidth() {
        return width;
    }
    public double getArea(){
        return width*height;

    }
    public double getPerimeter(){
        return 2*(width + height);
    }
}
