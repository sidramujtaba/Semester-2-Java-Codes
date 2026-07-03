import java.util.Date;
public class GeometricObjects {
    private String color;
    private boolean filled;
    private Date dateCreated;

    public GeometricObjects(){
        this.color = "White";
        this.filled = false;
        this.dateCreated = new Date();
    }
    public GeometricObjects(String color, boolean filled){
        this.color = color;
        this.filled = filled;
        this.dateCreated = new Date();

    }

    public void setColor(String color) {
        this.color = color; // this. only in constructors and setters not in getters as no paramerters passed
    }

    public String getColor() {
        return color;
    }
    public boolean isFilled(){
        return this.filled;
    }
    public Date getDateCreated(){
        return dateCreated;
    }
    public String toString(){ //
        return "Geometric Objects information: \n"+
                "Color:" + getColor() + "\n" +
                "filled:" + isFilled() + "\n" +
                "Date:" + getDateCreated() + "\n";


    } // alternate toString you need to create an object in constructor of the Geometric objects in main. java and call the methods to printed by
    //   obj.getcolor
}
