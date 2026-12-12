package pract3.part1.vehicles;

public class Car extends Vehicle {

    public Car() {
        this.engineType = "Combustion";
    }

    public Car(String model, String license, String color, int year,
               String ownerName, String insuranceNumber) {
        super(model, license, color, year,
                ownerName, insuranceNumber);
        this.engineType = "Combustion";
    }

    @Override
    public String vehicleType() {
        return "Car";
    }
}