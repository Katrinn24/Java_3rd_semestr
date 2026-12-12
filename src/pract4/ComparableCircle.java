package pract4;

public class ComparableCircle extends Circle {

    public ComparableCircle(double radius) {
        super(radius);
    }

    public int compareTo(ComparableCircle other) {
        return Double.compare(
                this.getArea(),
                other.getArea()
        );
    }
}
