import java.util.Date;

public abstract class GeometricObject {

    // Private fields
    private String color;
    private boolean filled;
    private java.util.Date dateCreated;

    // Protected no-arg constructor (# indicates protected modifier)
    protected GeometricObject() {
        this.dateCreated = new java.util.Date();
        this.color = "white";
        this.filled = false;
    }

    // Protected parameterized constructor
    protected GeometricObject(String color, boolean filled) {
        this.dateCreated = new java.util.Date();
        this.color = color;
        this.filled = filled;
    }

    // Getter for color
    public String getColor() {
        return color;
    }

    // Setter for color
    public void setColor(String color) {
        this.color = color;
    }

    // Getter for filled
    public boolean isFilled() {
        return filled;
    }

    // Setter for filled
    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    // Getter for dateCreated
    public java.util.Date getDateCreated() {
        return dateCreated;
    }

    // toString override
    @Override
    public String toString() {
        return "Created on " + dateCreated + "\nColor: " + color + " and filled: " + filled;
    }

    // Abstract methods — italicized in UML; must be overridden in subclasses
    public abstract double getArea();

    public abstract double getPerimeter();
}