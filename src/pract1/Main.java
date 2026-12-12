package pract1;

public class Main {

    public static void main(String[] args) {

        Car car1 = new Car();

        car1.setModel("BMW");
        car1.setLicense("A123BC");
        car1.setColor("Black");
        car1.setYear(2020);

        Car car2 = new Car("Audi");

        car2.setLicense("B456CD");
        car2.setColor("White");
        car2.setYear(2022);

        Car car3 = new Car(
                "Toyota",
                "C789EF",
                "Red",
                2018
        );

        System.out.println("=== Car 1 ===");
        car1.to_String();
        System.out.println("Age: " + car1.getAge());

        System.out.println();

        System.out.println("=== Car 2 ===");
        car2.to_String();
        System.out.println("Age: " + car2.getAge());

        System.out.println();

        System.out.println("=== Car 3 ===");
        car3.to_String();
        System.out.println("Age: " + car3.getAge());
    }
}