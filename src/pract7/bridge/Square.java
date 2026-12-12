package pract7.bridge;

public class Square extends Shape {
    public Square(DrawAPI drawAPI) {
        super(drawAPI);
    }

    @Override
    public void draw() {
        String[] outline = {
                "*********",
                "*       *",
                "*       *",
                "*       *",
                "*********"
        };
        drawAPI.draw("Квадрат", outline);
    }
}
