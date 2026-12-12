package pract7.bridge;

public class Circle extends Shape {
    public Circle(DrawAPI drawAPI) {
        super(drawAPI);
    }

    @Override
    public void draw() {
        String[] outline = {
                "  *****",
                " *     *",
                "*       *",
                " *     *",
                "  *****"
        };
        drawAPI.draw("Круг", outline);
    }
}
