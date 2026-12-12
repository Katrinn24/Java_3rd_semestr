package pract4;

import java.util.Date;

public abstract class GeometricObject
        implements Comparable<GeometricObject> {

    private String color = "white";
    private boolean filled;
    private Date dateCreated = new Date();

    public GeometricObject() {}

    public GeometricObject(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public abstract double getArea();

    @Override
    public int compareTo(GeometricObject other) {
        return Double.compare(getArea(), other.getArea());
    }

    public static GeometricObject max(
            GeometricObject obj1,
            GeometricObject obj2) {
        return obj1.compareTo(obj2) >= 0 ? obj1 : obj2;
    }

    @Override
    public String toString() {
        return "Color: " + color +
                ", filled: " + filled +
                ", date: " + dateCreated;
    }
}