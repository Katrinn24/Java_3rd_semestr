package pract7;

import pract7.bridge.Circle;
import pract7.bridge.ConsoleColor;
import pract7.bridge.Shape;
import pract7.bridge.Square;
import pract7.command.AirConditioner;
import pract7.command.RemoteControl;
import pract7.command.Television;
import pract7.command.TurnOffCommand;
import pract7.command.TurnOnCommand;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Television television = new Television();
        AirConditioner airConditioner = new AirConditioner();
        RemoteControl televisionRemote = new RemoteControl(
                new TurnOnCommand(television), new TurnOffCommand(television));
        RemoteControl airConditionerRemote = new RemoteControl(
                new TurnOnCommand(airConditioner), new TurnOffCommand(airConditioner));

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("""

                        Практика №7 · Вариант 2
                        1. Нарисовать фигуры (Bridge)
                        2. Включить телевизор (Command)
                        3. Выключить телевизор (Command)
                        4. Включить кондиционер (Command)
                        5. Выключить кондиционер (Command)
                        0. Выход
                        """);
                System.out.print("Выберите пункт: ");

                if (!scanner.hasNextLine()) {
                    return;
                }

                switch (scanner.nextLine().trim()) {
                    case "1" -> drawShapes();
                    case "2" -> televisionRemote.pressOn();
                    case "3" -> televisionRemote.pressOff();
                    case "4" -> airConditionerRemote.pressOn();
                    case "5" -> airConditionerRemote.pressOff();
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Выберите пункт от 0 до 5.");
                }
            }
        }
    }
//Пульт запускает команду, команда обращается к прибору, а прибор выполняет действие.
    private static void drawShapes() {
        Shape[] shapes = {
                new Circle(ConsoleColor.RED),
                new Circle(ConsoleColor.GREEN),
                new Square(ConsoleColor.RED),
                new Square(ConsoleColor.GREEN)
        };

        for (Shape shape : shapes) {
            shape.draw();
        }
    }
}
