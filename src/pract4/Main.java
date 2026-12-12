package pract4;

public class Main {

    public static void main(String[] args) {

        // Задания 1 и 2: Triangle и исключение
        try {
            Triangle triangle = new Triangle(3, 4, 5);

            triangle.setColor("red");
            triangle.setFilled(true);

            System.out.println(triangle);
            System.out.println("Area: " + triangle.getArea());
            System.out.println("Perimeter: " +
                    triangle.getPerimeter());

            Triangle wrong = new Triangle(1, 2, 10);

        } catch (IllegalTriangleException e) {
            System.out.println(e.getMessage());
        }

        // Задание 3: ComparableCircle
        ComparableCircle c1 = new ComparableCircle(5);
        ComparableCircle c2 = new ComparableCircle(10);

        System.out.println(
                "Circle comparison: " + c1.compareTo(c2)
        );

        // Задание 3: max()
        GeometricObject max = GeometricObject.max(
                new Circle(5),
                new Rectangle(4, 6)
        );

        System.out.println("Maximum area: " + max.getArea());

        // Задание 4: Colorable
        GeometricObject[] objects = {
                new Circle(3),
                new Square(4),
                new Rectangle(5, 6),
                new Square(2)
        };

        for (GeometricObject object : objects) {
            if (object instanceof Colorable) {
                ((Colorable) object).howToColor();
            }
        }
    }
}