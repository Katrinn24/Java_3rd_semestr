package pract2.app;

import pract2.vehicles.Car;
import pract2.vehicles.ElectricCar;
import pract2.vehicles.Vehicle;

public class Main {

    public static void main(String[] args) {

        Car car = new Car(
                "Toyota Camry",
                "A123BC",
                "Red",
                2022,
                "Anna",
                "INS-101",
                "Petrol"
        );

        ElectricCar electricCar = new ElectricCar(
                "Tesla Model 3",
                "E456FG",
                "White",
                2024,
                "Maria",
                "INS-202",
                75.5
        );

        car.setColor("Blue");
        car.setYear(2023);

        electricCar.setBatteryCapacity(82.0);
        electricCar.setOwnerName("Maria Ivanova");

        Vehicle[] vehicles = {car, electricCar};

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
            System.out.println("Vehicle type: " + vehicle.vehicleType());
            System.out.println();
        }
    }
}

